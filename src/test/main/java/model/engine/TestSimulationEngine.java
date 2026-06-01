package test.main.java.model.engine;

import main.java.model.engine.SimulationEngine;
import main.java.model.engine.ScenarioType;
import main.java.model.engine.SimulationConfig;
public class TestSimulationEngine {
    public static SimulationEngine engine = new SimulationEngine(TestSimulationConfig.config);
    public static void main(String[] args) {
        SimulationEngine engine = new SimulationEngine(new SimulationConfig(ScenarioType.USER_CHOICE));
        System.out.println(engine.getGrid());
        engine.step();
        System.out.println(engine.getGrid());
        engine.undo();
        System.out.println(engine.getGrid());
        engine.redo();
        System.out.println(engine.getGrid());
    }
}
