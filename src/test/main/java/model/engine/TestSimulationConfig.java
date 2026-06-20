package test.main.java.model.engine;

import main.java.model.config.BaseAnimalParams;
import main.java.model.config.CarnivoreParams;
import main.java.model.config.HerbivoreParams;
import main.java.model.config.PlantParams;
import main.java.model.config.SimulationConfig;
import main.java.model.config.ScenarioType;

public class TestSimulationConfig {

    public static SimulationConfig config = new SimulationConfig(ScenarioType.BALANCED, 40);
    public static SimulationConfig extinctionConfig = new SimulationConfig(ScenarioType.EXTINCTION, 40);
    public static SimulationConfig overpopulationConfig = new SimulationConfig(ScenarioType.OVERPOPULATION, 40);

    public static PlantParams plantParams = config.getPlantParams();
    public static HerbivoreParams herbivoreParams = config.getHerbivoreParams();
    public static CarnivoreParams carnivoreParams = config.getCarnivoreParams();
    public static BaseAnimalParams animalParams = config.getAnimalParams();

    public static HerbivoreParams extinctionHp = extinctionConfig.getHerbivoreParams();
    public static CarnivoreParams extinctionCp = extinctionConfig.getCarnivoreParams();
    public static HerbivoreParams overpopulationHp = overpopulationConfig.getHerbivoreParams();
    public static CarnivoreParams overpopulationCp = overpopulationConfig.getCarnivoreParams();

    public static void main(String[] args) {
        System.out.println("TestSimulationConfig loaded OK.");
    }
}
