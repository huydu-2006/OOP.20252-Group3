package model.engine;

import java.util.*;
import model.grid.Grid;
import model.organism.Carnivore;
import model.organism.Herbivore;
import model.organism.IReproducible;
import model.organism.Organism;
import model.organism.Plant;
import model.tracker.*;

public class SimulationEngine {

    private Grid grid;
    private int tick;
    private boolean running;
    private SimulationConfig config;
    private EnergyTracker energyTracker;
    private PopulationTracker populationTracker;
    private Random random;
    private int ticksSinceLastPlantSpawn;
    private Caretaker caretaker;

    public SimulationEngine(SimulationConfig config) {
        this.config = config;
        this.grid = new Grid(config.getGridWidth(), config.getGridHeight());
        this.tick = 0;
        this.running = false;
        this.energyTracker = new EnergyTracker(config.getEnergyEfficiency());
        this.populationTracker = new PopulationTracker(config.getMaxHistorySize());
        this.random = new Random();
        this.ticksSinceLastPlantSpawn = 0;
        spawnInitialOrganisms();
        this.caretaker = new Caretaker(config.getMaxHistorySize());
        caretaker.push(createMemento());
    }

    public boolean step() {
        List<Organism> organisms = new ArrayList<>(grid.getOrganisms());
        Collections.shuffle(organisms);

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

        for (Organism org : grid.getOrganisms()) {
            if (!org.isAlive()) {
                grid.clearOrganism(org.getX(), org.getY());
            }
        }

        for (Organism offspring : newOffspring) {
            grid.addOrganism(offspring.getX(), offspring.getY(), offspring);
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
        caretaker.clear();
        caretaker.push(createMemento());
        return true;
    }

    public int getTick() {
        return tick;
    }

    private void spawnOrganisms(int count, IOrganismFactory organismFactory) {
        for (int i = 0; i < count; i++) {
            int[] position = findRandomEmptyPosition();
            if (position == null) {
                return;
            }

            int x = position[0];
            int y = position[1];
            grid.addOrganism(x, y, organismFactory.create(x, y));
        }
    }

    public void spawnInitialOrganisms() {
        spawnOrganisms(config.getInitialPlants(),
                (int x, int y) -> new Plant(x, y, config.getPlantInitialEnergy(), this.config));
        spawnOrganisms(config.getInitialHerbivores(),
                (int x, int y) -> new Herbivore(x, y, config.getHerbivoreInitialEnergy(), this.config));
        spawnOrganisms(config.getInitialCarnivores(),
                (int x, int y) -> new Carnivore(x, y, config.getCarnivoreInitialEnergy(), this.config));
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
            (x, y) -> new Plant(x, y, config.getPlantInitialEnergy(), this.config));

        ticksSinceLastPlantSpawn = 0;
    }

    public boolean undo() {
        if (!canUndo()) return false;
        EcosystemSnapshot memento = caretaker.undo();
        restoreFromMemento(memento);
        return true;
    }

    public boolean redo() {
        if (!canRedo()) return false;
        EcosystemSnapshot memento = caretaker.redo();
        restoreFromMemento(memento);
        return true;
    }

    public boolean canUndo() { return caretaker.canUndo(); }
    public boolean canRedo() { return caretaker.canRedo(); }
    public int getHistorySize() { return caretaker.getHistorySize(); }
    public int getHistoryPointer() { return caretaker.getPointer(); }
    public boolean isHistoryAtTip() { return caretaker.isAtTip(); }

    private EcosystemSnapshot createMemento() {
        List<EntityData> entityList = new ArrayList<>();
        for (Organism org : grid.getOrganisms()) {
            int tsp = 0;
            if (org instanceof Plant p) {
                tsp = p.getTimeSinceSpawn();
            }
            entityList.add(new EntityData(
                org.getClass().getSimpleName(),
                org.getX(), org.getY(), org.getEnergy(), org.getAge(), tsp));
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

    private void restoreFromMemento(EcosystemSnapshot memento) {
        grid.clearOrganisms();
        Organism.setCounter(memento.organismCounter);

        for (EntityData e : memento.entities) {
            Organism org = switch (e.type()) {
                case "Plant" -> new Plant(e.x(), e.y(), e.energy(), config);
                case "Herbivore" -> new Herbivore(e.x(), e.y(), e.energy(), config);
                case "Carnivore" -> new Carnivore(e.x(), e.y(), e.energy(), config);
                default -> throw new IllegalStateException("Unknown type: " + e.type());
            };
            org.setAge(e.age());
            if (org instanceof Plant p) {
                p.setTimeSinceSpawn(e.timeSinceSpawn());
            }
            grid.addOrganism(e.x(), e.y(), org);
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

    public record EntityData(String type, int x, int y, double energy, int age, int timeSinceSpawn) {}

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

    public int[] findRandomEmptyPosition() {
        int width = config.getGridWidth();
        int height = config.getGridHeight();

        for (int attempts = 0; attempts < 100; attempts++) {
            int x = random.nextInt(height);
            int y = random.nextInt(width);
            if (grid.isEmpty(x, y)) {
                return new int[] {x, y};
            }
        }
        return null;
    }
}
