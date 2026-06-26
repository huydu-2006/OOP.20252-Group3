package main.java.model.tracker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;


public record EnergyTrackerState(Map<Integer, Double> totalEnergyByLevel, List<Double> energyFlowLog, double transferEfficiency) {
    public EnergyTrackerState {
        totalEnergyByLevel = Collections.unmodifiableMap(new LinkedHashMap<>(totalEnergyByLevel));
        energyFlowLog = Collections.unmodifiableList(new ArrayList<>(energyFlowLog));
    }
}