package model.tracker;

import java.util.List;
import model.organism.Organism;

public interface Tracker {
    void update(List<Organism> organisms);
    void reset();
}
