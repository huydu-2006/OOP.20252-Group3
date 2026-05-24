package main.java.model.tracker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import main.java.model.organism.Carnivore;
import main.java.model.organism.Herbivore;
import main.java.model.organism.Organism;
import main.java.model.organism.Plant;

public class EnergyTracker implements Tracker {
    public static final int LEVEL_PLANT = 0;
    public static final int LEVEL_HERBIVORE = 1;
    public static final int LEVEL_CARNIVORE = 2;

    private double totalPlantEnergy;
    private double totalHerbivoreEnergy;
    private double totalCarnivoreEnergy;
    private final List<Double> energyFlowLog;
    private double transferEfficiency;

    public EnergyTracker(double transferEfficiency) {
        if (transferEfficiency <= 0 || transferEfficiency > 1)
            throw new IllegalArgumentException("transferEfficiency must be in (0,1)");
        this.transferEfficiency = transferEfficiency;
        this.energyFlowLog = new ArrayList<>();
        this.totalPlantEnergy = 0.0;
        this.totalHerbivoreEnergy = 0.0;
        this.totalCarnivoreEnergy = 0.0;
    }

    @Override
    public void update(List<Organism> organisms) {
        double sumPlant = 0, sumHerb = 0, sumCarn = 0;
        for (Organism o : organisms) {
            if (!o.isAlive()) continue;
            if (o instanceof Plant) sumPlant += o.getEnergy();
            else if (o instanceof Herbivore) sumHerb += o.getEnergy();
            else if (o instanceof Carnivore) sumCarn += o.getEnergy();
        }
        this.totalPlantEnergy = sumPlant;
        this.totalHerbivoreEnergy = sumHerb;
        this.totalCarnivoreEnergy = sumCarn;
        energyFlowLog.add(sumPlant + sumHerb + sumCarn);
    }

    public double getTotalEnergy(int level) {
        return switch (level) {
            case LEVEL_PLANT -> totalPlantEnergy;
            case LEVEL_HERBIVORE -> totalHerbivoreEnergy;
            case LEVEL_CARNIVORE -> totalCarnivoreEnergy;
            default -> 0.0;
        };
    }

    public double getTransferRate(int fromLevel) {
        double source = getTotalEnergy(fromLevel);
        double target = getTotalEnergy(fromLevel + 1);
        if (source <= 0) return transferEfficiency;
        return Math.min(target/source, 1.0);
    }

    public List<Double> getEnergyFlowLog() {
        return Collections.unmodifiableList(energyFlowLog);
    }

    public double calcEcosystemHealth() {
        double devPlant = Math.abs(getTransferRate(LEVEL_PLANT) - transferEfficiency)/transferEfficiency;
        double devHerb = Math.abs(getTransferRate(LEVEL_HERBIVORE) - transferEfficiency)/transferEfficiency;
        return Math.max(0.0, 1.0 - (devPlant + devHerb) / 2.0);
    }

    public double getTransferEfficiency() { 
        return transferEfficiency; 
    }

    public void setTransferEfficiency(double v) {
        if (v <= 0 || v > 1) throw new IllegalArgumentException("must be in (0,1)");
        this.transferEfficiency = v;
    }
    
    public void restoreState(List<Double> energyFlowLog, double totalPlantEnergy,
                              double totalHerbivoreEnergy, double totalCarnivoreEnergy) {
        this.energyFlowLog.clear();
        this.energyFlowLog.addAll(energyFlowLog);
        this.totalPlantEnergy = totalPlantEnergy;
        this.totalHerbivoreEnergy = totalHerbivoreEnergy;
        this.totalCarnivoreEnergy = totalCarnivoreEnergy;
    }

    @Override
    public void reset() {
        totalPlantEnergy = totalHerbivoreEnergy = totalCarnivoreEnergy = 0.0;
        energyFlowLog.clear();
    }

    @Override
    public String toString() {
        return String.format("EnergyTracker[plant=%.1f, herb=%.1f, carn=%.1f, health=%.2f]", totalPlantEnergy, totalHerbivoreEnergy, totalCarnivoreEnergy, calcEcosystemHealth());
    }
}
