package test.main.java.model.grid;

import main.java.model.grid.*;
import main.java.model.organism.Organism;
import main.java.model.organism.Plant;
import test.main.java.model.engine.*;
import test.main.java.model.engine.factory.TestIOrganismFactory;

import java.util.List;

public class TestGrid {
    private static int size = TestSimulationConfig.config.getGridSize();
    public static void main(String[] args) {
        Grid a = new Grid(size);
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                a.placeOrganism(i, j, TestIOrganismFactory.plantFactory.create(i, j));
            }
        }

        int count = 0;
        List<Organism> lst = a.getOrganisms();
        for (Organism o : lst) {
            if (o instanceof Plant) {
                count++;
            }
        }
        System.out.println(a);
    }
}
