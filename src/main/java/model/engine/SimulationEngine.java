package main.java.model.engine;

import java.util.*;

import main.java.model.config.SimulationConfig;
import main.java.model.grid.Grid;
import main.java.model.grid.IGridRead;
import main.java.model.organism.*;
import main.java.model.tracker.*;

public class SimulationEngine {

    private Grid grid;
    private int tick;
    private boolean running;
    private SimulationConfig config;
    private EnergyTracker energyTracker;
    private PopulationTracker populationTracker;
    private int ticksSinceLastPlantSpawn;
    private SimulationHistory history;
    private OrganismFactory organismFactory;

    public SimulationEngine(SimulationConfig config) throws IllegalArgumentException {
        this(config, null);
    }

    public SimulationEngine(SimulationConfig config, Long seed) throws IllegalArgumentException {
        if (config == null) throw new IllegalArgumentException("Config cannot be null.");
        if (seed != null) {
            SimulationRandom.setSeed(seed);
        }
        this.config = config;
        this.grid = new Grid(config.getGridSize());
        this.tick = 0;
        this.running = false;
        this.energyTracker = new EnergyTracker(config.getEnergyEfficiency());
        this.populationTracker = new PopulationTracker(config.getMaxHistorySize());
        this.ticksSinceLastPlantSpawn = 0;
        this.organismFactory = new OrganismFactory(grid, config);

        spawnInitialOrganisms();
        populationTracker.update(grid.getOrganisms());
        energyTracker.update(grid.getOrganisms());
        this.history = new SimulationHistory(grid, config.getMaxHistorySize());
        history.capture(tick, ticksSinceLastPlantSpawn, populationTracker, energyTracker);
    }

    public boolean step() {
        List<Organism> organisms = new ArrayList<>(grid.getOrganisms());
        SimulationRandom.shuffle(organisms);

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
                Organism occupant = grid.getOrganismAt(newX, newY);
                if (occupant != null && !occupant.isAlive()) {
                    grid.clearOrganism(newX, newY);
                }
                grid.clearOrganism(oldX, oldY);
                if (!grid.placeOrganism(newX, newY, org)) {
                    org.setPosition(oldX, oldY);
                    grid.placeOrganism(oldX, oldY, org);
                }
            }

            if (org instanceof IReproducible && org.isAlive()) {
                Organism offspring = ((IReproducible) org).reproduce();
                if (offspring != null && grid.isValidPosition(offspring.getX(), offspring.getY())) {
                    newOffspring.add(offspring);
                }
            }
        }

        for (Organism org : grid.getOrganisms()) {
            if (!org.isAlive()) {
                grid.clearOrganism(org.getX(), org.getY());
            }
        }

        for (Organism offspring : newOffspring) {
            grid.placeOrganism(offspring.getX(), offspring.getY(), offspring);
        }

        tick++;
        ticksSinceLastPlantSpawn++;
        spawnPlants();
        populationTracker.update(grid.getOrganisms());
        energyTracker.update(grid.getOrganisms());
        history.capture(tick, ticksSinceLastPlantSpawn, populationTracker, energyTracker);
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

    public boolean isRunning() {
        return running;
    }

    public void reset() {
        grid.clearOrganisms();
        populationTracker.reset();
        energyTracker.reset();
        tick = 0;
        ticksSinceLastPlantSpawn = 0;
        running = false;
        spawnInitialOrganisms();
        populationTracker.update(grid.getOrganisms());
        energyTracker.update(grid.getOrganisms());
        history.clear();
        history.capture(tick, ticksSinceLastPlantSpawn, populationTracker, energyTracker);
    }

    public int getTick() {
        return tick;
    }

    private void spawnOrganisms(int count, OrganismType organismType) {
        for (int i = 0; i < count; i++) {
            int[] position = grid.findRandomEmptyPosition();
            if (position == null) {
                continue;
            }

            int x = position[0];
            int y = position[1];
            grid.placeOrganism(x, y, organismFactory.createOrganism(organismType, x, y));
        }
    }

    private void spawnInitialOrganisms() {
        spawnOrganisms(config.getInitialPlants(), OrganismType.PLANT);
        spawnOrganisms(config.getInitialHerbivores(), OrganismType.HERBIVORE);
        spawnOrganisms(config.getInitialCarnivores(), OrganismType.CARNIVORE);
    }

    private void spawnPlants() {
        if (ticksSinceLastPlantSpawn < config.getPlantSpawnInterval()) return;
        int currentPlantCount = 0;
        for (Organism org : grid.getOrganisms()) {
            if (org.getOrganismType() == OrganismType.PLANT) {
                currentPlantCount++;
            }
        }

        if (currentPlantCount >= config.getMaxPlants()) return;
        int toSpawn = Math.min(config.getPlantsPerSpawn(), config.getMaxPlants() - currentPlantCount);
        spawnOrganisms(toSpawn, OrganismType.PLANT);

        ticksSinceLastPlantSpawn = 0;
    }

    public boolean undo() {
        if (isRunning() || !history.canUndo()) return false;
        SimulationHistory.EcosystemSnapshot memento = history.undo();
        history.restoreFromMemento(memento, grid, organismFactory, populationTracker, energyTracker);
        this.tick = memento.tick();
        this.ticksSinceLastPlantSpawn = memento.ticksSinceLastPlantSpawn();
        return true;
    }

    public boolean redo() {
        if (isRunning() || !history.canRedo()) return false;
        SimulationHistory.EcosystemSnapshot memento = history.redo();
        history.restoreFromMemento(memento, grid, organismFactory, populationTracker, energyTracker);
        this.tick = memento.tick();
        this.ticksSinceLastPlantSpawn = memento.ticksSinceLastPlantSpawn();
        return true;
    }

    public IGridRead getGrid() {
        return grid;
    }

    public PopulationTracker getPopulationTracker() {
        return populationTracker;
    }

    public EnergyTracker getEnergyTracker() {
        return  energyTracker;
    }
}
