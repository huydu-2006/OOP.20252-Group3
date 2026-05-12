package model.engine;

import model.grid.Grid;
import model.organism.Organism;
import model.organism.Plant;
import model.organism.Herbivore;
import model.organism.Carnivore;
import model.organism.IReproducible;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import model.tracker.*;

public class SimulationEngine {

    private Grid grid;
    private List<Organism> organisms;
    private int tick;
    private boolean running;
    private SimulationConfig config;
    private EnergyTracker energyTracker;
    private PopulationTracker populationTracker;
    private Random random;

    public SimulationEngine(SimulationConfig config) {
        this.config = config;
        this.grid = new Grid(config.getGridWidth(), config.getGridHeight());
        this.organisms = new ArrayList<>();
        this.tick = 0;
        this.running = false;
        this.energyTracker = new EnergyTracker();
        this.populationTracker = new PopulationTracker();
        this.random = new Random();
        clearInitialGridPlants();
        spawnInitialOrganisms();
    }

    private void clearInitialGridPlants() {
        for (int x = 0; x < config.getGridWidth(); x++) {
            for (int y = 0; y < config.getGridHeight(); y++) {
                grid.clearOrganism(x, y);
            }
        }
    }

    public boolean step() {
        List<Organism> newOffspring = new ArrayList<>();

        for (Organism org : organisms) {
            if (!org.isAlive()) {
                continue;
            }

            int oldX = org.getX();
            int oldY = org.getY();

            org.update();

            int newX = org.getX();
            int newY = org.getY();

            if ((oldX != newX || oldY != newY) && grid.isValidPosition(newX, newY)) {
                grid.clearOrganism(oldX, oldY);
                grid.addOrganism(newX, newY, org);
            }

            if (org instanceof IReproducible && org.isAlive()) {
                Organism offspring = ((IReproducible) org).reproduce();
                if (offspring != null && grid.isValidPosition(offspring.getX(), offspring.getY())) {
                    newOffspring.add(offspring);
                }
            }
        }

        for (Organism offspring : newOffspring) {
            organisms.add(offspring);
            grid.addOrganism(offspring.getX(), offspring.getY(), offspring);
        }

        List<Organism> dead = new ArrayList<>();
        for (Organism org : organisms) {
            if (!org.isAlive()) {
                dead.add(org);
            }
        }
        for (Organism org : dead) {
            if (grid.isValidPosition(org.getX(), org.getY())) {
                grid.clearOrganism(org.getX(), org.getY());
            }
            organisms.remove(org);
        }

        tick++;
        return true;
    }

    public boolean run() {
        if (running) {
            return false;
        }
        running = true;
        return true;
    }

    public boolean pause() {
        if (!running) {
            return false;
        }
        running = false;
        return true;
    }

    public boolean reset() {
        for (int x = 0; x < config.getGridWidth(); x++) {
            for (int y = 0; y < config.getGridHeight(); y++) {
                grid.clearOrganism(x, y);
            }
        }
        organisms.clear();
        populationTracker.reset();
        energyTracker.rest();
        tick = 0;
        running = false;
        spawnInitialOrganisms();
        return true;
    }

    public void spawnInitialOrganisms() {
        int width = config.getGridWidth();
        int height = config.getGridHeight();
        int speed = config.getMovementSpeed();

        for (int i = 0; i < config.getInitialPlants(); i++) {
            int x, y;
            do {
                x = random.nextInt(width);
                y = random.nextInt(height);
            } while(!grid.isEmpty(x, y));

            Plant plant = new Plant(x, y, 5.0, 1.0, 5);
            organisms.add(plant);
            grid.addOrganism(x, y, plant);
        }

        for (int i = 0; i < config.getInitialHerbivores(); i++) {
            int x, y;
            do {
                x = random.nextInt(width);
                y = random.nextInt(height);
            } while(!grid.isEmpty(x, y));

            Herbivore herbivore = new Herbivore(x, y, 15.0, speed, 3, 20.0);
            organisms.add(herbivore);
            grid.addOrganism(x, y, herbivore);
        }

        for (int i = 0; i < config.getInitialCanivores(); i++) {
            int x, y;
            do {
                x = random.nextInt(width);
                y = random.nextInt(height);
            } while(!grid.isEmpty(x, y));

            Carnivore carnivore = new Carnivore(x, y, 20.0, speed, 5, 30.0);
            organisms.add(carnivore);
            grid.addOrganism(x, y, carnivore);
        }
    }

    public Grid getGrid() {
        return grid;
    }

    public int getTick() {
        return tick;
    }

    public boolean isRunning() {
        return running;
    }
}
