package test.main.java.model.engine.factory;

import main.java.model.engine.SimulationConfig;
import main.java.model.engine.factory.IOrganismFactory;
import main.java.model.organism.Carnivore;
import main.java.model.organism.Herbivore;
import main.java.model.organism.Organism;
import main.java.model.organism.Plant;
import test.main.java.model.engine.TestSimulationConfig;

public class TestIOrganismFactory {
    private static SimulationConfig config = TestSimulationConfig.config;
    public static IOrganismFactory plantFactory = (int x, int y) -> new Plant(x, y, config.getPlantInitialEnergy(), config);
    public static IOrganismFactory herbivoreFactory = (int x, int y) -> new Herbivore(x, y, config.getHerbivoreInitialEnergy(), config);
    public static IOrganismFactory carnivoreFactory = (int x, int y) -> new Carnivore(x, y, config.getCarnivoreInitialEnergy(), config);

    public static void main(String[] args) {
        Organism a = plantFactory.create(0, 0);
        Organism b = herbivoreFactory.create(0, 0);
        Organism c = carnivoreFactory.create(0, 0);

        assert a.getClass().equals(Herbivore.class);
        assert b.getClass().equals(Carnivore.class);
        assert c.getClass().equals(Plant.class);
        // pass
    }
}
