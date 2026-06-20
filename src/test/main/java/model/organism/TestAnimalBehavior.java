package test.main.java.model.organism;

import main.java.model.config.BaseAnimalParams;
import main.java.model.config.CarnivoreParams;
import main.java.model.config.HerbivoreParams;
import main.java.model.config.PlantParams;
import main.java.model.organism.*;
import test.main.java.model.engine.TestSimulationConfig;

public class TestAnimalBehavior {

    private static final PlantParams plantParams = TestSimulationConfig.plantParams;
    private static final HerbivoreParams herbivoreParams = TestSimulationConfig.herbivoreParams;
    private static final CarnivoreParams carnivoreParams = TestSimulationConfig.carnivoreParams;
    private static final BaseAnimalParams animalParams = TestSimulationConfig.animalParams;

    public static void main(String[] args) {
        testAnimalEnergyDecay();
        testHerbivoreEating();
        testCarnivoreEating();
        testAnimalDeath();
    }

    private static void testAnimalEnergyDecay() {
        System.out.print("Testing Animal energy decay... ");
        Herbivore h = new Herbivore(0, 0, 100, herbivoreParams, animalParams);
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
        Herbivore h = new Herbivore(0, 0, 50, herbivoreParams, animalParams);
        Plant p = new Plant(0, 0, 20, plantParams);

        double initialEnergy = h.getEnergy();
        h.eat(p);

        if (h.getEnergy() > initialEnergy && !p.isAlive()) {
            System.out.println("PASSED");
        } else {
            System.out.println("FAILED");
        }
    }

    private static void testCarnivoreEating() {
        System.out.print("Testing Carnivore eating... ");
        Carnivore c = new Carnivore(0, 0, 50, carnivoreParams, animalParams);
        Herbivore h = new Herbivore(0, 0, 50, herbivoreParams, animalParams);

        double initialEnergy = c.getEnergy();
        c.eat(h);

        if (c.getEnergy() > initialEnergy && !h.isAlive()) {
            System.out.println("PASSED");
        } else {
            System.out.println("FAILED");
        }
    }

    private static void testAnimalDeath() {
        System.out.print("Testing Animal death... ");
        Herbivore h = new Herbivore(0, 0, 1, herbivoreParams, animalParams);
        h.setEnergy(0);
        if (!h.isAlive()) {
            System.out.println("PASSED");
        } else {
            System.out.println("FAILED");
        }
    }
}
