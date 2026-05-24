package main.java.model.engine;

import java.util.ArrayList;
import java.util.List;

public class Caretaker {
    private final List<SimulationEngine.EcosystemSnapshot> history = new ArrayList<>();
    private int pointer = -1;
    private final int MAX_HISTORY;

    public Caretaker(int historySize) {
        MAX_HISTORY =  historySize;
    }

    public void push(SimulationEngine.EcosystemSnapshot snapshot) {
        if (history.size() > pointer + 1) {
            while (history.size() > pointer + 1) {
                history.removeLast();
            }
        }
        history.add(snapshot);
        pointer = history.size() - 1;
        // dealing out of bound memory
        if (history.size() > MAX_HISTORY) {
            history.removeFirst();
            pointer = history.size() - 1;
        }
    }

    public SimulationEngine.EcosystemSnapshot undo() {
        if (pointer <= 0) return null;
        pointer--;
        return history.get(pointer);
    }

    public SimulationEngine.EcosystemSnapshot redo() {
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

    public int getHistorySize() {
        return history.size();
    }

    public int getPointer() {
        return pointer;
    }

    public boolean isAtTip() {
        return pointer == history.size() - 1;
    }

    public void clear() {
        history.clear();
        pointer = -1;
    }
}
