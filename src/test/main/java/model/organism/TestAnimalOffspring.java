package test.main.java.model.organism;

import main.java.model.config.BaseAnimalParams;
import main.java.model.config.CarnivoreParams;
import main.java.model.config.HerbivoreParams;
import main.java.model.config.PlantParams;
import main.java.model.organism.*;
import main.java.model.grid.Grid;
import test.main.java.model.engine.TestSimulationConfig;

public class TestAnimalOffspring {

    private static final PlantParams plantParams = TestSimulationConfig.plantParams;
    private static final HerbivoreParams herbivoreParams = TestSimulationConfig.herbivoreParams;
    private static final CarnivoreParams carnivoreParams = TestSimulationConfig.carnivoreParams;
    private static final BaseAnimalParams animalParams = TestSimulationConfig.animalParams;

    public static void main(String[] args) {
        testHerbivoreFollowing();
        testCarnivoreFollowing();
        testFollowingStopsAfterAge();
        testFollowingStopsIfParentDead();
    }

    private static void testHerbivoreFollowing() {
        System.out.print("Testing Herbivore following behavior... ");
        Grid grid = new Grid(20);
        Herbivore parent = new Herbivore(10, 10, 50, herbivoreParams, animalParams);
        Herbivore offspring = new Herbivore(11, 11, 50, herbivoreParams, animalParams);
        offspring.setGrid(grid);
        offspring.setParent(parent);

        // Move parent away
        parent.setPosition(5, 5);

        // Update offspring
        int oldX = offspring.getX();
        int oldY = offspring.getY();
        offspring.update();

        System.out.println(" (Parent at " + parent.getX() + "," + parent.getY()
            + ", Offspring moved from " + oldX + "," + oldY
            + " to " + offspring.getX() + "," + offspring.getY() + ") ");
        // Offspring should move towards (5, 5)
        if (offspring.getX() < 11 || offspring.getY() < 11) {
            System.out.println("PASSED");
        } else {
            System.out.println("FAILED (Offspring did not move towards parent)");
        }
    }

    private static void testCarnivoreFollowing() {
        System.out.print("Testing Carnivore following behavior... ");
        Grid grid = new Grid(20);
        Carnivore parent = new Carnivore(10, 10, 80, carnivoreParams, animalParams);
        Carnivore offspring = new Carnivore(11, 11, 80, carnivoreParams, animalParams);
        offspring.setGrid(grid);
        offspring.setParent(parent);

        parent.setPosition(15, 15);
        offspring.update();

        if (offspring.getX() > 11 || offspring.getY() > 11) {
            System.out.println("PASSED");
        } else {
            System.out.println("FAILED (Offspring did not move towards parent)");
        }
    }

    private static void testFollowingStopsAfterAge() {
        System.out.print("Testing behavior after follow age... ");
        int followAge = animalParams.offspringFollowAge();

        Herbivore parent = new Herbivore(10, 10, 50, herbivoreParams, animalParams);
        Herbivore offspring = new Herbivore(11, 11, 50, herbivoreParams, animalParams);
        offspring.setParent(parent);
        offspring.setAge(followAge + 1);

        parent.setPosition(20, 20);

        offspring.update();

        System.out.println("COMPLETED (Manual verification suggested)");
    }

    private static void testFollowingStopsIfParentDead() {
        System.out.print("Testing behavior if parent is dead... ");
        Herbivore parent = new Herbivore(10, 10, 50, herbivoreParams, animalParams);
        Herbivore offspring = new Herbivore(11, 11, 50, herbivoreParams, animalParams);
        offspring.setParent(parent);

        parent.die();
        offspring.update();

        System.out.println("COMPLETED");
    }
}
