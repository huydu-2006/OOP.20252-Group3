package main.java.model.tracker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import main.java.model.organism.Organism;
import main.java.model.organism.OrganismType;

public class EnergyTracker {
    private static final Map<OrganismType, Integer> TRACKED_LEVELS = new LinkedHashMap<>();
    static {
        TRACKED_LEVELS.put(OrganismType.PLANT, 0);
        TRACKED_LEVELS.put(OrganismType.HERBIVORE, 1);
        TRACKED_LEVELS.put(OrganismType.CARNIVORE, 2);
        // TRACKED_LEVELS.put(OrganismType.OMNIVORE, 3);
    }

    public static final int LEVEL_PLANT = 0;
    public static final int LEVEL_HERBIVORE = 1;
    public static final int LEVEL_CARNIVORE = 2;

    private final Map<Integer, Double> totalEnergyByLevel = new LinkedHashMap<>();
    private final List<Double> energyFlowLog;
    private double transferEfficiency;

    public EnergyTracker(double transferEfficiency) {
        if (transferEfficiency <= 0 || transferEfficiency > 1) throw new IllegalArgumentException("transferEfficiency must be in (0,1)");
        this.transferEfficiency = transferEfficiency;
        this.energyFlowLog = new ArrayList<>();
        for (int level : TRACKED_LEVELS.values()) {
            totalEnergyByLevel.put(level, 0.0);
        }
    }

    public void update(List<Organism> organisms) {
        Map<Integer, Double> sums = new LinkedHashMap<>();
        for (int level : TRACKED_LEVELS.values()) sums.put(level, 0.0);

        for (Organism o : organisms) {
            if (!o.isAlive()) continue;
            Integer level = TRACKED_LEVELS.get(o.getOrganismType());
            if (level != null) sums.merge(level, o.getEnergy(), Double::sum);
        }

        totalEnergyByLevel.putAll(sums);
        double total = sums.values().stream().mapToDouble(Double::doubleValue).sum();
        energyFlowLog.add(total);
    }

    // State export/apply
    // Đóng gói toàn bộ state thành một immutable snapshot
    public EnergyTrackerState exportState() {
        return new EnergyTrackerState(totalEnergyByLevel, energyFlowLog, transferEfficiency);
    }

    // Khôi phục state từ snapshot — thay thế restoreState() cũ.
    public void applyState(EnergyTrackerState state) {
        totalEnergyByLevel.putAll(state.totalEnergyByLevel());
        energyFlowLog.clear();
        energyFlowLog.addAll(state.energyFlowLog());
        this.transferEfficiency = state.transferEfficiency();
    }
    // Getters/Setters 

    public double getTotalEnergy(int level) {
        return totalEnergyByLevel.getOrDefault(level, 0.0);
    }

    public double getTransferRate(int fromLevel) {
        double source = getTotalEnergy(fromLevel);
        double target = getTotalEnergy(fromLevel + 1);
        if (source <= 0) return transferEfficiency;
        return Math.min(target / source, 1.0);
    }

    public List<Double> getEnergyFlowLog() {
        return Collections.unmodifiableList(energyFlowLog);
    }

    public double calcEcosystemHealth() {
        double devPlant = Math.abs(getTransferRate(LEVEL_PLANT) - transferEfficiency) / transferEfficiency;
        double devHerb  = Math.abs(getTransferRate(LEVEL_HERBIVORE) - transferEfficiency) / transferEfficiency;
        return Math.max(0.0, 1.0 - (devPlant + devHerb) / 2.0);
    }

    public double getTransferEfficiency() { 
        return transferEfficiency; 
    }

    public void setTransferEfficiency(double v) {
        if (v <= 0 || v > 1) throw new IllegalArgumentException("must be in (0,1)");
        this.transferEfficiency = v;
    }

    public void reset() {
        totalEnergyByLevel.replaceAll((k, v) -> 0.0);
        energyFlowLog.clear();
    }

    @Override
    public String toString() {
        return String.format("EnergyTracker[plant=%.1f, herb=%.1f, carn=%.1f, health=%.2f]",
                getTotalEnergy(LEVEL_PLANT),
                getTotalEnergy(LEVEL_HERBIVORE),
                getTotalEnergy(LEVEL_CARNIVORE),
                calcEcosystemHealth());
    }
}
