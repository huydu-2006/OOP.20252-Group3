package test.main.java.model.engine;

import main.java.model.engine.SimulationEngine;
import main.java.model.engine.ScenarioType;
import main.java.model.engine.SimulationConfig;
import main.java.model.tracker.PopulationTracker;

public class TestSimulationEngine {
    public static SimulationEngine engine = new SimulationEngine(TestSimulationConfig.config);
    public static void main(String[] args) {
        SimulationEngine engine = new SimulationEngine(TestSimulationConfig.extinctionConfig);
        engine.run();
        for (int i = 0; i < 1000; i++) {
            engine.step();
        }

        PopulationTracker tracker = engine.getPopulationTracker();
        System.out.println(tracker.getCurrentCount("plant") + " " + tracker.getCurrentCount("herbivore") + " " + tracker.getCurrentCount("carnivore"));
    }
}
