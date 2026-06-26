package main.java.model.engine;

import java.util.*;

import main.java.model.grid.Grid;
import main.java.model.organism.*;
import main.java.model.tracker.EnergyTracker;
import main.java.model.tracker.EnergyTrackerState;
import main.java.model.tracker.PopulationTracker;
import main.java.model.tracker.PopulationTrackerState;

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

        populationTracker.applyState(memento.populationState);
        energyTracker.applyState(memento.energyState);
    }

    private EcosystemSnapshot createMemento(int tick, int ticksSinceLastPlantSpawn,
                                            PopulationTracker populationTracker,
                                            EnergyTracker energyTracker) {
        List<EntityState> entityList = new ArrayList<>();
        for (Organism org : grid.getOrganisms()) {
            entityList.add(org.exportState());
        }

        PopulationTrackerState populationState = populationTracker.exportState();
        EnergyTrackerState energyState = energyTracker.exportState();

        return new EcosystemSnapshot(tick, ticksSinceLastPlantSpawn,
                entityList, populationState, energyState);
    }

    public static class EcosystemSnapshot {
        private final int tick;
        private final int ticksSinceLastPlantSpawn;
        private final List<EntityState> entities;
        private final PopulationTrackerState populationState;
        private final EnergyTrackerState energyState;

        EcosystemSnapshot(int tick, int ticksSinceLastPlantSpawn,
                          List<EntityState> entities,
                          PopulationTrackerState populationState,
                          EnergyTrackerState energyState) {
            this.tick = tick;
            this.ticksSinceLastPlantSpawn = ticksSinceLastPlantSpawn;
            this.entities = List.copyOf(entities);
            this.populationState = populationState;
            this.energyState = energyState;
        }

        public int tick() {
            return tick;
        }

        public int ticksSinceLastPlantSpawn() {
            return ticksSinceLastPlantSpawn;
        }
    }
}
