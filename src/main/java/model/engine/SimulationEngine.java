package main.java.model.engine;

import java.util.*;
import main.java.model.engine.factory.IOrganismFactory;
import main.java.model.grid.Grid;
import main.java.model.organism.Carnivore;
import main.java.model.organism.Herbivore;
import main.java.model.organism.IReproducible;
import main.java.model.organism.Organism;
import main.java.model.organism.Plant;
import main.java.model.tracker.*;

public class SimulationEngine {

    private Grid grid;
    private int tick;
    private boolean running;
    private SimulationConfig config;
    private EnergyTracker energyTracker;
    private PopulationTracker populationTracker;
    private int ticksSinceLastPlantSpawn;
    private Caretaker caretaker;
    public IOrganismFactory plantFactory, herbivoreFactory, carnivoreFactory;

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
        plantFactory = new IOrganismFactory() {
            @Override
            public Organism create(int x, int y) {
                return new Plant(x, y, config.getPlantInitialEnergy(), config);
            }

            @Override
            public Organism create(int x, int y, double energy) {
                return new Plant(x, y, energy, config);
            }
        };
        herbivoreFactory = new IOrganismFactory() {
            @Override
            public Organism create(int x, int y) {
                return new Herbivore(x, y, config.getHerbivoreInitialEnergy(), config);
            }
            @Override
            public Organism create(int x, int y, double energy) {
                return new Herbivore(x, y, energy, config);
            }
        };
        carnivoreFactory = new IOrganismFactory() {
            @Override
            public Organism create(int x, int y) {
                return new Carnivore(x, y, config.getCarnivoreInitialEnergy(), config);
            }
            @Override
            public Organism create(int x, int y, double energy) {
                return new Carnivore(x, y, energy, config);
            }
        };

        spawnInitialOrganisms();
        populationTracker.update(grid.getOrganisms());
        energyTracker.update(grid.getOrganisms());
        this.caretaker = new Caretaker(config.getMaxHistorySize());
        caretaker.push(createMemento());
        config.lockCriticalState();
    }

    public boolean step() {
        List<Organism> organisms = new ArrayList<>(grid.getOrganisms());
        Collections.shuffle(organisms, SimulationRandom.getRandom());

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
        caretaker.push(createMemento());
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

    public boolean reset() {
        grid.clearOrganisms();
        populationTracker.reset();
        energyTracker.reset();
        tick = 0;
        ticksSinceLastPlantSpawn = 0;
        running = false;
        spawnInitialOrganisms();
        populationTracker.update(grid.getOrganisms());
        energyTracker.update(grid.getOrganisms());
        caretaker.clear();
        caretaker.push(createMemento());
        return true;
    }

    public int getTick() {
        return tick;
    }

    private void spawnOrganisms(int count, IOrganismFactory organismFactory) {
        for (int i = 0; i < count; i++) {
            int[] position = grid.findRandomEmptyPosition();
            if (position == null) {
                continue;
            }

            int x = position[0];
            int y = position[1];
            grid.placeOrganism(x, y, organismFactory.create(x, y));
        }
    }

    private void spawnInitialOrganisms() {
        spawnOrganisms(config.getInitialPlants(), plantFactory);
        spawnOrganisms(config.getInitialHerbivores(), herbivoreFactory);
        spawnOrganisms(config.getInitialCarnivores(), carnivoreFactory);
    }

    private void spawnPlants() {
        if (ticksSinceLastPlantSpawn < config.getPlantSpawnInterval()) return;
        int currentPlantCount = 0;
        for (Organism org : grid.getOrganisms()) {
            if (org instanceof Plant) {
                currentPlantCount++;
            }
        }

        if (currentPlantCount >= config.getMaxPlants()) return;
        int toSpawn = Math.min(config.getPlantsPerSpawn(), config.getMaxPlants() - currentPlantCount);
        spawnOrganisms(toSpawn,
            plantFactory);

        ticksSinceLastPlantSpawn = 0;
    }

    public boolean undo() {
        if (!caretaker.canUndo()) return false;
        EcosystemSnapshot memento = caretaker.undo();
        restoreFromMemento(memento);
        return true;
    }

    public boolean redo() {
        if (!caretaker.canRedo()) return false;
        EcosystemSnapshot memento = caretaker.redo();
        restoreFromMemento(memento);
        return true;
    }

    private EcosystemSnapshot createMemento() {
        List<EntityData> entityList = new ArrayList<>();
        for (Organism org : grid.getOrganisms()) {
            entityList.add(new EntityData(
                org.getClass().getSimpleName(),
                org.getX(), org.getY(), org.getEnergy(), org.getAge()));
        }

        List<Integer> plantHist =  populationTracker.getPlantHistory();
        List<Integer> herbHist =  populationTracker.getHerbivoreHistory();
        List<Integer> carnHist =  populationTracker.getCarnivoreHistory();
        int tick =  getTick();

        List<Double> energyLog = energyTracker.getEnergyFlowLog();
        double plantE = energyTracker.getTotalEnergy(EnergyTracker.LEVEL_PLANT);
        double herbE = energyTracker.getTotalEnergy(EnergyTracker.LEVEL_HERBIVORE);
        double carnE = energyTracker.getTotalEnergy(EnergyTracker.LEVEL_CARNIVORE);

        return new EcosystemSnapshot(tick, ticksSinceLastPlantSpawn, Organism.getCounter(),
            entityList, plantHist, herbHist, carnHist, tick, energyLog,
            plantE, herbE, carnE);
    }

    private void restoreFromMemento(EcosystemSnapshot memento) throws IllegalStateException{
        grid.clearOrganisms();
        Organism.setCounter(memento.organismCounter);

        for (EntityData e : memento.entities) {
            Organism org = switch (e.type()) {
                case "Plant" -> plantFactory.create(e.x, e.y,  e.energy);
                case "Herbivore" -> herbivoreFactory.create(e.x, e.y,  e.energy);
                case "Carnivore" -> carnivoreFactory.create(e.x, e.y,  e.energy);
                default -> throw new IllegalStateException("Unknown type: " + e.type());
            };
            org.setAge(e.age());
            grid.placeOrganism(e.x(), e.y(), org);
        }

        this.tick = memento.tick;
        this.ticksSinceLastPlantSpawn = memento.ticksSinceLastPlantSpawn;

        populationTracker.restoreState(
            memento.plantHistory, memento.herbivoreHistory,
            memento.carnivoreHistory, memento.populationTrackerTick);
        energyTracker.restoreState(
            memento.energyFlowLog, memento.totalPlantEnergy,
            memento.totalHerbivoreEnergy, memento.totalCarnivoreEnergy);
    }

    public record EntityData(String type, int x, int y, double energy, int age) {}

    public static class EcosystemSnapshot {
        private final int tick;
        private final int ticksSinceLastPlantSpawn;
        private final int organismCounter;
        private final List<EntityData> entities;
        private final List<Integer> plantHistory;
        private final List<Integer> herbivoreHistory;
        private final List<Integer> carnivoreHistory;
        private final int populationTrackerTick;
        private final List<Double> energyFlowLog;
        private final double totalPlantEnergy;
        private final double totalHerbivoreEnergy;
        private final double totalCarnivoreEnergy;

        private EcosystemSnapshot(int tick, int ticksSinceLastPlantSpawn, int organismCounter,
                List<EntityData> entities, List<Integer> plantHistory, List<Integer> herbivoreHistory,
                List<Integer> carnivoreHistory, int populationTrackerTick, List<Double> energyFlowLog,
                double totalPlantEnergy, double totalHerbivoreEnergy, double totalCarnivoreEnergy) {
            this.tick = tick;
            this.ticksSinceLastPlantSpawn = ticksSinceLastPlantSpawn;
            this.organismCounter = organismCounter;
            this.entities = List.copyOf(entities);
            this.plantHistory = List.copyOf(plantHistory);
            this.herbivoreHistory = List.copyOf(herbivoreHistory);
            this.carnivoreHistory = List.copyOf(carnivoreHistory);
            this.populationTrackerTick = populationTrackerTick;
            this.energyFlowLog = List.copyOf(energyFlowLog);
            this.totalPlantEnergy = totalPlantEnergy;
            this.totalHerbivoreEnergy = totalHerbivoreEnergy;
            this.totalCarnivoreEnergy = totalCarnivoreEnergy;
        }
    }

    public Grid getGrid() {
        return grid;
    }

    public PopulationTracker getPopulationTracker() {
        return populationTracker;
    }

    public EnergyTracker getEnergyTracker() {
        return  energyTracker;
    }
}
