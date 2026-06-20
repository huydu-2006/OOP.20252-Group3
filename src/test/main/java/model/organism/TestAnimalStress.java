package test.main.java.model.organism;

import main.java.model.config.BaseAnimalParams;
import main.java.model.config.CarnivoreParams;
import main.java.model.config.HerbivoreParams;
import main.java.model.config.PlantParams;
import main.java.model.grid.Grid;
import main.java.model.organism.*;
import test.main.java.model.engine.TestSimulationConfig;

public class TestAnimalStress {

    private static final PlantParams plantParams = TestSimulationConfig.plantParams;
    private static final HerbivoreParams herbivoreParams = TestSimulationConfig.herbivoreParams;
    private static final CarnivoreParams carnivoreParams = TestSimulationConfig.carnivoreParams;
    private static final BaseAnimalParams animalParams = TestSimulationConfig.animalParams;

    public static void main(String[] args) {
        testBoundaryWandering();
        testBoundaryTargetSeeking();
        testReproductionInCrowdedGrid();
        testEnergyExhaustionDeath();
    }

    private static void testBoundaryWandering() {
        System.out.print("Testing Boundary Wandering (Top-Left 0,0)... ");
        Grid grid = new Grid(5);
        Herbivore h = new Herbivore(0, 0, 100, herbivoreParams, animalParams);
        h.setGrid(grid);

        // Run many updates to increase chance of "illegal" move
        for (int i = 0; i < 50; i++) {
            h.update();
            if (h.getX() < 0 || h.getY() < 0 || h.getX() >= 5 || h.getY() >= 5) {
                System.out.println("FAILED (Out of bounds at " + h.getX() + "," + h.getY() + ")");
                return;
            }
        }
        System.out.println("PASSED");
    }

    private static void testBoundaryTargetSeeking() {
        System.out.print("Testing Boundary Target Seeking (Target at 4,4)... ");
        Grid grid = new Grid(5);
        Herbivore h = new Herbivore(0, 0, 100, herbivoreParams, animalParams);
        Plant p = new Plant(4, 4, 20, plantParams);
        h.setGrid(grid);

        // Target is at the very edge. Animal should move towards it but never exceed 4,4
        for (int i = 0; i < 20; i++) {
            h.update();
            if (h.getX() < 0 || h.getY() < 0 || h.getX() >= 5 || h.getY() >= 5) {
                System.out.println("FAILED (Out of bounds during seek at " + h.getX() + "," + h.getY() + ")");
                return;
            }
        }
        System.out.println("PASSED");
    }

    private static void testReproductionInCrowdedGrid() {
        System.out.print("Testing Reproduction in Crowded Grid... ");
        Grid grid = new Grid(3);

        // Fill a 3x3 grid entirely
        Herbivore parent = new Herbivore(1, 1, 500, herbivoreParams, animalParams); // In the center
        grid.placeOrganism(1, 1, parent);

        // Place plants in all 8 neighbors
        int[][] directions = {{-1,-1},{-1,0},{-1,1},{0,-1},{0,1},{1,-1},{1,0},{1,1}};
        for (int[] d : directions) {
            grid.placeOrganism(1 + d[0], 1 + d[1],
                new Plant(1 + d[0], 1 + d[1], 10, plantParams));
        }

        // Parent has high energy and is forced to reproduce
        Organism offspring = parent.reproduce();

        if (offspring == null) {
            System.out.println("PASSED (No offspring born in crowded space)");
        } else {
            System.out.println("FAILED (Offspring born despite no empty neighbors)");
        }
    }

    private static void testEnergyExhaustionDeath() {
        System.out.print("Testing Death by Energy Exhaustion... ");
        // Calculate decay for maxEnergy=100 (Herbivore)
        double decayPerTick = animalParams.energyDecayRate() * herbivoreParams.maxEnergy();
        Herbivore h = new Herbivore(0, 0, decayPerTick - 0.1, herbivoreParams, animalParams);

        h.update();
        if (!h.isAlive() || h.getEnergy() <= 0) {
            System.out.println("PASSED");
        } else {
            System.out.println("FAILED (Animal survived with " + h.getEnergy() + " energy)");
        }
    }
}
