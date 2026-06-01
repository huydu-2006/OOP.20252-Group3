package test.main.java.model.organism;

import main.java.model.organism.*;
import main.java.model.grid.Grid;
import test.main.java.model.engine.TestSimulationConfig;

public class TestAnimalBehavior {

    public static void main(String[] args) {
        testAnimalEnergyDecay();
        testHerbivoreEating();
        testCarnivoreEating();
        testAnimalDeath();
    }

    private static void testAnimalEnergyDecay() {
        System.out.print("Testing Animal energy decay... ");
        IOrganismConfig config = TestSimulationConfig.config;
        Grid grid = new Grid(10, 10);
        Herbivore h = new Herbivore(5, 5, 100, config);
        h.setGrid(grid);
        double initialEnergy = h.getEnergy();
        h.update();
        if (h.getEnergy() < initialEnergy) {
            System.out.println("PASSED");
        } else {
            System.out.println("FAILED (Energy did not decrease)");
        }
    }

    private static void testHerbivoreEating() {
        System.out.print("Testing Herbivore eating... ");
        IOrganismConfig config = TestSimulationConfig.config;
        Herbivore h = new Herbivore(0, 0, 50, config);
        Plant p = new Plant(0, 0, 20, config);
        
        double initialEnergy = h.getEnergy();
        h.eat(null, p);
        
        if (h.getEnergy() > initialEnergy && !p.isAlive()) {
            System.out.println("PASSED");
        } else {
            System.out.println("FAILED");
        }
    }

    private static void testCarnivoreEating() {
        System.out.print("Testing Carnivore eating... ");
        IOrganismConfig config = TestSimulationConfig.config;
        Carnivore c = new Carnivore(0, 0, 50, config);
        Herbivore h = new Herbivore(0, 0, 50, config);
        
        double initialEnergy = c.getEnergy();
        c.eat(null, h);
        
        if (c.getEnergy() > initialEnergy && !h.isAlive()) {
            System.out.println("PASSED");
        } else {
            System.out.println("FAILED");
        }
    }

    private static void testAnimalDeath() {
        System.out.print("Testing Animal death... ");
        IOrganismConfig config = TestSimulationConfig.config;
        Herbivore h = new Herbivore(0, 0, 1, config);
        h.setEnergy(0);
        if (!h.isAlive()) {
            System.out.println("PASSED");
        } else {
            System.out.println("FAILED");
        }
    }
}
