package main.java.model.engine;

import java.util.*;

import main.java.model.grid.Grid;
import main.java.model.organism.*;
import main.java.model.tracker.*;

public class SimulationHistory {
    private Grid grid;
    private final Caretaker caretaker;

    public SimulationHistory(Grid grid, int maxHistorySize) {
        this.grid = grid;
        this.caretaker = new Caretaker(maxHistorySize);
    }

    public void capture(int tick, int ticksSinceLastPlantSpawn,
                        PopulationTracker populationTracker, EnergyTracker energyTracker) {
        caretaker.push(createMemento(tick, ticksSinceLastPlantSpawn,
                populationTracker, energyTracker));
    }

    public EcosystemSnapshot undo() {
        return caretaker.undo();
    }

    public EcosystemSnapshot redo() {
        return caretaker.redo();
    }

    public boolean canUndo() {
        return caretaker.canUndo();
    }

    public boolean canRedo() {
        return caretaker.canRedo();
    }

    public void clear() {
        caretaker.clear();
    }

    public void restoreFromMemento(EcosystemSnapshot memento, Grid grid,
                                   OrganismFactory organismFactory,
                                   PopulationTracker populationTracker,
                                   EnergyTracker energyTracker) {
        grid.clearOrganisms();

        for (EntityState e : memento.entities) {
            Organism org = organismFactory.createOrganism(e.organismType(), e.x(), e.y(), e.energy());
            org.applyState(e);
            grid.placeOrganism(e.x(), e.y(), org);
        }

        populationTracker.restoreState(
                memento.plantHistory, memento.herbivoreHistory,
                memento.carnivoreHistory);
        energyTracker.restoreState(
                memento.energyFlowLog, memento.totalPlantEnergy,
                memento.totalHerbivoreEnergy, memento.totalCarnivoreEnergy);
    }

    private EcosystemSnapshot createMemento(int tick, int ticksSinceLastPlantSpawn,
                                            PopulationTracker populationTracker,
                                            EnergyTracker energyTracker) {
        List<EntityState> entityList = new ArrayList<>();
        for (Organism org : grid.getOrganisms()) {
            entityList.add(org.exportState());
        }

        List<Integer> plantHist = populationTracker.getPlantHistory();
        List<Integer> herbHist = populationTracker.getHerbivoreHistory();
        List<Integer> carnHist = populationTracker.getCarnivoreHistory();

        List<Double> energyLog = energyTracker.getEnergyFlowLog();
        double plantE = energyTracker.getTotalEnergy(EnergyTracker.LEVEL_PLANT);
        double herbE = energyTracker.getTotalEnergy(EnergyTracker.LEVEL_HERBIVORE);
        double carnE = energyTracker.getTotalEnergy(EnergyTracker.LEVEL_CARNIVORE);

        return new EcosystemSnapshot(tick, ticksSinceLastPlantSpawn,
                entityList, plantHist, herbHist, carnHist, energyLog,
                plantE, herbE, carnE);
    }

    public static class EcosystemSnapshot {
        private final int tick;
        private final int ticksSinceLastPlantSpawn;
        private final List<EntityState> entities;
        private final List<Integer> plantHistory;
        private final List<Integer> herbivoreHistory;
        private final List<Integer> carnivoreHistory;
        private final List<Double> energyFlowLog;
        private final double totalPlantEnergy;
        private final double totalHerbivoreEnergy;
        private final double totalCarnivoreEnergy;

        EcosystemSnapshot(int tick, int ticksSinceLastPlantSpawn,
                          List<EntityState> entities, List<Integer> plantHistory, List<Integer> herbivoreHistory,
                          List<Integer> carnivoreHistory, List<Double> energyFlowLog,
                          double totalPlantEnergy, double totalHerbivoreEnergy, double totalCarnivoreEnergy) {
            this.tick = tick;
            this.ticksSinceLastPlantSpawn = ticksSinceLastPlantSpawn;
            this.entities = List.copyOf(entities);
            this.plantHistory = List.copyOf(plantHistory);
            this.herbivoreHistory = List.copyOf(herbivoreHistory);
            this.carnivoreHistory = List.copyOf(carnivoreHistory);
            this.energyFlowLog = List.copyOf(energyFlowLog);
            this.totalPlantEnergy = totalPlantEnergy;
            this.totalHerbivoreEnergy = totalHerbivoreEnergy;
            this.totalCarnivoreEnergy = totalCarnivoreEnergy;
        }

        public int tick() {
            return tick;
        }

        public int ticksSinceLastPlantSpawn() {
            return ticksSinceLastPlantSpawn;
        }
    }
}
