package test.main.java.model.grid;

import main.java.model.grid.Cell;
import test.main.java.model.engine.factory.TestIOrganismFactory;
public class TestCell {
    public static void main(String[] args) {
        Cell a = new Cell(0, 0);
        Cell b = new Cell(0, 1, TestIOrganismFactory.plantFactory.create(0, 1));
//        Cell c = new Cell(0, 2, null);
        System.out.println(a.isEmpty() + " " + b.isEmpty());
        System.out.println(b.placeOrganism(TestIOrganismFactory.herbivoreFactory.create(0, 0)));
        System.out.println(a.placeOrganism(TestIOrganismFactory.herbivoreFactory.create(0, 1)));
    }
}
