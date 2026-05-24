package main.java.model.tracker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import main.java.model.organism.Carnivore;
import main.java.model.organism.Herbivore;
import main.java.model.organism.Organism;
import main.java.model.organism.Plant;
 
public class PopulationTracker implements Tracker {
    private final List<Integer> plantHistory;
    private final List<Integer> herbivoreHistory;
    private final List<Integer> carnivoreHistory;
    private final int maxHistorySize;
    private int currentTick;
  
    public PopulationTracker(int maxHistorySize) {
        if (maxHistorySize < 1) throw new IllegalArgumentException("maxHistorySize must be >= 1");
        this.maxHistorySize = maxHistorySize;
        this.plantHistory = new ArrayList<>();
        this.herbivoreHistory = new ArrayList<>();
        this.carnivoreHistory = new ArrayList<>();
        this.currentTick = 0;
    }
 
    @Override
    public void update(List<Organism> organisms) {
        int countPlant = 0;
        int countHerbivore = 0;
        int countCarnivore = 0;
        for (Organism o : organisms) {
            if (!o.isAlive()) continue;
            if (o instanceof Plant) countPlant++;
            else if (o instanceof Herbivore) countHerbivore++;
            else if (o instanceof Carnivore) countCarnivore++;
        }
        addWithLimit(plantHistory, countPlant);
        addWithLimit(herbivoreHistory, countHerbivore);
        addWithLimit(carnivoreHistory, countCarnivore);
        currentTick++;
    }
 
    public List<Integer> getPlantHistory() {
        return Collections.unmodifiableList(plantHistory);
    }
 
    public List<Integer> getHerbivoreHistory() {
        return Collections.unmodifiableList(herbivoreHistory);
    }
 
    public List<Integer> getCarnivoreHistory() {
        return Collections.unmodifiableList(carnivoreHistory);
    }

    public int getCurrentCount(String type) {
        List<Integer> history = resolveHistory(type);
        if (history == null || history.isEmpty()) return 0;
        return history.get(history.size() - 1);
    }
 
    public int getCurrentTick() {
        return currentTick;
    }
 
    public void restoreState(List<Integer> plantHistory, List<Integer> herbivoreHistory,
                              List<Integer> carnivoreHistory, int currentTick) {
        this.plantHistory.clear();
        this.plantHistory.addAll(plantHistory);
        this.herbivoreHistory.clear();
        this.herbivoreHistory.addAll(herbivoreHistory);
        this.carnivoreHistory.clear();
        this.carnivoreHistory.addAll(carnivoreHistory);
        this.currentTick = currentTick;
    }

    @Override
    public void reset() {
        plantHistory.clear();
        herbivoreHistory.clear();
        carnivoreHistory.clear();
        currentTick = 0;
    }
  
    private void addWithLimit(List<Integer> list, int value) {
        if (list.size() >= maxHistorySize) list.remove(0);
        list.add(value);
    }
 
    private List<Integer> resolveHistory(String type) {
        if (type == null) return null;
        return switch (type.toLowerCase()) {
            case "plant" -> plantHistory;
            case "herbivore" -> herbivoreHistory;
            case "carnivore" -> carnivoreHistory;
            default -> null;
        };
    }
 
    @Override
    public String toString() {
        return String.format("PopulationTracker[tick=%d, plant=%d, herb=%d, carn=%d]", currentTick, getCurrentCount("plant"), getCurrentCount("herbivore"), getCurrentCount("carnivore"));
    }
}
