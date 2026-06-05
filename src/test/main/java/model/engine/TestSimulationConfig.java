package test.main.java.model.engine;

import main.java.model.engine.SimulationConfig;
import main.java.model.engine.ScenarioType;
public class TestSimulationConfig {
    public static SimulationConfig config = new SimulationConfig(ScenarioType.BALANCED);
    public static SimulationConfig extinctionConfig = new SimulationConfig(ScenarioType.EXTINCTION);
    public static SimulationConfig overpopulationConfig = new SimulationConfig(ScenarioType.OVERPOPULATION);

    public static void main(String[] args) {

    }
}
