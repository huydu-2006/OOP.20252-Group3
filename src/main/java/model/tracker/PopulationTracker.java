package main.java.model.tracker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import main.java.model.organism.Organism;
import main.java.model.organism.OrganismType;

public class PopulationTracker {
    private static final Map<OrganismType, String> TRACKED_TYPES = new LinkedHashMap<>();
    static {
        TRACKED_TYPES.put(OrganismType.PLANT, "plant");
        TRACKED_TYPES.put(OrganismType.HERBIVORE, "herbivore");
        TRACKED_TYPES.put(OrganismType.CARNIVORE, "carnivore");
        // TRACKED_TYPES.put(OrganismType.OMNIVORE, "omnivore");
    }
    private final Map<String, List<Integer>> histories = new LinkedHashMap<>();
    private final int maxHistorySize;

    public PopulationTracker(int maxHistorySize) {
        if (maxHistorySize < 1)
            throw new IllegalArgumentException("maxHistorySize must be >= 1");
        this.maxHistorySize = maxHistorySize;
        for (String key : TRACKED_TYPES.values()) {
            histories.put(key, new ArrayList<>());
        }
    }

    public void update(List<Organism> organisms) {
        Map<String, Integer> counts = new LinkedHashMap<>();
        for (String key : TRACKED_TYPES.values()) counts.put(key, 0);

        for (Organism o : organisms) {
            if (!o.isAlive()) continue;
            String key = TRACKED_TYPES.get(o.getOrganismType());
            if (key != null) counts.merge(key, 1, Integer::sum);
        }

        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            addWithLimit(histories.get(entry.getKey()), entry.getValue());
        }
    }

    public PopulationTrackerState exportState() {
        return new PopulationTrackerState(histories);
    }

    public void applyState(PopulationTrackerState state) {
        for (Map.Entry<String, List<Integer>> entry : state.histories().entrySet()) {
            List<Integer> target = histories.get(entry.getKey());
            if (target != null) {
                target.clear();
                target.addAll(entry.getValue());
            }
        }
    }

    public List<Integer> getPlantHistory()     { return getHistory("plant"); }
    public List<Integer> getHerbivoreHistory() { return getHistory("herbivore"); }
    public List<Integer> getCarnivoreHistory() { return getHistory("carnivore"); }

    public List<Integer> getHistory(String type) {
        List<Integer> list = histories.get(type == null ? "" : type.toLowerCase());
        if (list == null) return Collections.emptyList();
        return Collections.unmodifiableList(list);
    }

    public int getCurrentCount(String type) {
        List<Integer> history = histories.get(type == null ? "" : type.toLowerCase());
        if (history == null || history.isEmpty()) return 0;
        return history.get(history.size() - 1);
    }

    public void reset() {
        histories.values().forEach(List::clear);
    }

    private void addWithLimit(List<Integer> list, int value) {
        if (list.size() >= maxHistorySize) list.remove(0);
        list.add(value);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("PopulationTracker[");
        for (String key : TRACKED_TYPES.values()) {
            sb.append(key).append("=").append(getCurrentCount(key)).append(", ");
        }
        if (sb.charAt(sb.length() - 2) == ',') sb.setLength(sb.length() - 2);
        return sb.append("]").toString();
    }
}