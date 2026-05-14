package model.engine;

import java.util.*;
import model.grid.Grid;
import model.organism.Carnivore;
import model.organism.Herbivore;
import model.organism.IContainIGridReadable;
import model.organism.IReproducible;
import model.organism.Organism;
import model.organism.Plant;
import model.tracker.*;

public class SimulationEngine {

    private Grid grid;
    private int tick;
    private boolean running;
    private SimulationConfig config;
    private Tracker energyTracker;
    private Tracker populationTracker;
    private Random random;
    private int ticksSinceLastPlantSpawn;

    public SimulationEngine(SimulationConfig config) {
        this.config = config;
        this.grid = new Grid(config.getGridWidth(), config.getGridHeight());
        this.tick = 0;
        this.running = false;
        this.energyTracker = new EnergyTracker(config.getEnergyEfficiency()); // Example transfer efficiency
        this.populationTracker = new PopulationTracker(config.getMaxHistorySize());
        this.random = new Random();
        this.ticksSinceLastPlantSpawn = 0;
        grid.clearOrganisms();
        spawnInitialOrganisms();
    }

    public boolean step() {
        List<Organism> snapshot = new ArrayList<>(grid.getOrganisms());
        Collections.shuffle(snapshot);

        List<Organism> newOffspring = new ArrayList<>();

        for (Organism org : snapshot) {
            if (!org.isAlive()) {
                continue;
            }

            int oldX = org.getX();
            int oldY = org.getY();

            if (org instanceof IContainIGridReadable) {
                ((IContainIGridReadable) org).setGrid(this.grid);
            }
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

        for (Organism org : grid.getOrganisms()) {
            if (!org.isAlive() && grid.isValidPosition(org.getX(), org.getY())) {
                grid.clearOrganism(org.getX(), org.getY());
            }
        }

        for (Organism offspring : newOffspring) {
            grid.addOrganism(offspring.getX(), offspring.getY(), offspring);
        }

        tick++;
        ticksSinceLastPlantSpawn++;
        populationTracker.update(grid.getOrganisms());
        energyTracker.update(grid.getOrganisms());
        spawnPlants();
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
        populationTracker.reset();
        energyTracker.reset();
        tick = 0;
        ticksSinceLastPlantSpawn = 0;
        running = false;
        spawnInitialOrganisms();
        return true;
    }

    public void spawnInitialOrganisms() {
        int width = config.getGridWidth();
        int height = config.getGridHeight();

        for (int i = 0; i < config.getInitialPlants(); i++) {
            int x, y;
            int attempts = 0;
            do {
                x = random.nextInt(width);
                y = random.nextInt(height);
                attempts++;
            } while(!grid.isEmpty(x, y) && attempts < 100);

            if (grid.isEmpty(x, y)) {
                Plant plant = new Plant(x, y, config.getPlantInitialEnergy(), this.config);
                grid.addOrganism(x, y, plant);
            }
        }

        for (int i = 0; i < config.getInitialHerbivores(); i++) {
            int x, y;
            int attempts = 0;
            do {
                x = random.nextInt(width);
                y = random.nextInt(height);
                attempts++;
            } while(!grid.isEmpty(x, y) && attempts < 100);

            if (grid.isEmpty(x, y)) {
                Herbivore herbivore = new Herbivore(x, y, config.getHerbivoreInitialEnergy(), this.config);
                grid.addOrganism(x, y, herbivore);
            }
        }

        for (int i = 0; i < config.getInitialCarnivores(); i++) {
            int x, y;
            int attempts = 0;
            do {
                x = random.nextInt(width);
                y = random.nextInt(height);
                attempts++;
            } while(!grid.isEmpty(x, y) && attempts < 100);

            if (grid.isEmpty(x, y)) {
                Carnivore carnivore = new Carnivore(x, y, config.getCarnivoreInitialEnergy(), this.config);
                grid.addOrganism(x, y, carnivore);
            }
        }
    }

    private void spawnPlants() {
        int currentPlantCount = 0;
        for (Organism org : grid.getOrganisms()) {
            if (org instanceof Plant && org.isAlive()) {
                currentPlantCount++;
            }
        }

        int maxPlants = config.getMaxPlants();
        if (currentPlantCount >= maxPlants) return;

        if (ticksSinceLastPlantSpawn < config.getPlantSpawnInterval()) return;

        int width = config.getGridWidth();
        int height = config.getGridHeight();
        int toSpawn = Math.min(config.getPlantsPerSpawn(), maxPlants - currentPlantCount);

        for (int i = 0; i < toSpawn; i++) {
            int x, y;
            int attempts = 0;
            do {
                x = random.nextInt(width);
                y = random.nextInt(height);
                attempts++;
            } while (!grid.isEmpty(x, y) && attempts < 100);

            if (grid.isEmpty(x, y)) {
                Plant plant = new Plant(x, y, config.getPlantInitialEnergy(), this.config);
                grid.addOrganism(x, y, plant);
            }
        }

        ticksSinceLastPlantSpawn = 0;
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
