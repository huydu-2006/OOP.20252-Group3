package model.engine;

import java.util.ArrayList;
import java.util.List;

public class Caretaker {
    private final List<SimulationHistory.EcosystemSnapshot> history;
    private int pointer = -1;
    private final int maxHistory;

    public Caretaker(int historySize) {
        this.history = new ArrayList<>();
        maxHistory = historySize;
    }

    public void push(SimulationHistory.EcosystemSnapshot snapshot) {
        // flush upper snapshot (create new branch of history)
        if (history.size() > pointer + 1) {
            while (history.size() > pointer + 1) {
                history.removeLast();
            }
        }
        history.add(snapshot);
        pointer = history.size() - 1;
        // dealing out of bound memory
        if (history.size() > maxHistory) {
            history.removeFirst();
            pointer = history.size() - 1;
        }
    }

    public SimulationHistory.EcosystemSnapshot undo() {
        if (pointer <= 0) return null;
        pointer--;
        return history.get(pointer);
    }

    public SimulationHistory.EcosystemSnapshot redo() {
        if (pointer >= history.size() - 1) return null;
        pointer++;
        return history.get(pointer);
    }

    public boolean canUndo() {
        return pointer > 0;
    }

    public boolean canRedo() {
        return pointer < history.size() - 1;
    }

    public void clear() {
        history.clear();
        pointer = -1;
    }
}
