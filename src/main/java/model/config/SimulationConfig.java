package main.java.model.config;

import main.java.model.organism.OrganismType;

import java.util.Map;

public class SimulationConfig {
    private final int gridSize;
    private final int maxHistorySize = 1000;

    private final BaseAnimalParams animalParams;
    private final PlantParams plantParams;
    private final HerbivoreParams herbivoreParams;
    private final CarnivoreParams carnivoreParams;

    private final int initialPlants;
    private final int initialHerbivores;
    private final int initialCarnivores;
    private final Map<OrganismType, Integer> initialPopulations;

    private final double plantCapacityRatio;
    private final int plantSpawnInterval;
    private final int plantsPerSpawn;

    // Preset Scenario
    public SimulationConfig(ScenarioType scenario, int gridSize) throws IllegalArgumentException {
        ScenarioPreset preset = ScenarioPreset.of(scenario);
        if (preset == null) {
            throw new IllegalArgumentException("USER_CHOICE requires explicit params. "
                    + "Use the constructor with all params instead.");
        }
        this.gridSize = gridSize;
        this.animalParams = BaseAnimalParams.DEFAULT;
        this.plantParams = preset.plantParams();
        this.herbivoreParams = preset.herbivoreParams();
        this.carnivoreParams = preset.carnivoreParams();
        this.initialPlants = preset.initialPlants();
        this.initialHerbivores = preset.initialHerbivores();
        this.initialCarnivores = preset.initialCarnivores();
        this.initialPopulations = Map.of(
                OrganismType.PLANT, this.initialPlants,
                OrganismType.HERBIVORE, this.initialHerbivores,
                OrganismType.CARNIVORE, this.initialCarnivores
        );
        this.plantCapacityRatio = preset.plantCapacityRatio();
        this.plantSpawnInterval = preset.plantSpawnInterval();
        this.plantsPerSpawn = (int) (0.025 * getMaxPlants());
    }

    // User choice config
    public SimulationConfig(int gridSize,
                            PlantParams plantParams,
                            HerbivoreParams herbivoreParams,
                            CarnivoreParams carnivoreParams,
                            BaseAnimalParams animalParams,
                            int initialPlants,
                            int initialHerbivores,
                            int initialCarnivores,
                            double plantCapacityRatio,
                            int plantSpawnInterval) {
        this.gridSize = gridSize;
        this.plantParams = plantParams;
        this.herbivoreParams = herbivoreParams;
        this.carnivoreParams = carnivoreParams;
        this.animalParams = animalParams;
        this.initialPlants = initialPlants;
        this.initialHerbivores = initialHerbivores;
        this.initialCarnivores = initialCarnivores;
        this.initialPopulations = Map.of(
                OrganismType.PLANT, this.initialPlants,
                OrganismType.HERBIVORE, this.initialHerbivores,
                OrganismType.CARNIVORE, this.initialCarnivores
        );
        this.plantCapacityRatio = plantCapacityRatio;
        this.plantSpawnInterval = plantSpawnInterval;
        this.plantsPerSpawn = (int) (0.025 * getMaxPlants());
    }

    public int getGridSize() {
        return gridSize;
    }

    public int getMaxHistorySize() {
        return maxHistorySize;
    }

    public int getInitialCarnivores() {
        return initialCarnivores;
    }

    public int getPlantSpawnInterval() {
        return plantSpawnInterval;
    }

    public int getPlantsPerSpawn() {
        return plantsPerSpawn;
    }

    public int getMaxPlants() {
        return (int) (gridSize * gridSize * plantCapacityRatio);
    }

    public Map<OrganismType, Integer> getInitialPopulations() {
        return initialPopulations;
    }

    public BaseAnimalParams getAnimalParams() {
        return animalParams;
    }

    public PlantParams getPlantParams() {
        return plantParams;
    }

    public HerbivoreParams getHerbivoreParams() {
        return herbivoreParams;
    }

    public CarnivoreParams getCarnivoreParams() {
        return carnivoreParams;
    }

    public double getEnergyEfficiency() {
        return animalParams.energyEfficiency();
    }
}
