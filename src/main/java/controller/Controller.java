package main.java.controller;

import javax.swing.JOptionPane;
import javax.swing.Timer;
import main.java.model.config.BaseAnimalParams;
import main.java.model.config.CarnivoreParams;
import main.java.model.config.HerbivoreParams;
import main.java.model.config.PlantParams;
import main.java.model.config.ScenarioType;
import main.java.model.config.SimulationConfig;
import main.java.model.engine.SimulationEngine;
import main.java.model.tracker.EnergyTracker;
import main.java.view.screens.SimulationScreen;

public class Controller {
    private SimulationEngine engine;
    private SimulationScreen view;
    private main.java.view.config.SimulationConfig viewConfig;
    private Timer timer;
    private SimulationConfig modelConfig;

    public Controller(SimulationScreen view, main.java.view.config.SimulationConfig viewConfig) {
        this.view = view;
        initModel(viewConfig);
        initTimer();
        bindControls();
        refreshView();
    }

    private void initModel(main.java.view.config.SimulationConfig viewConfig) {
        ScenarioType scenarioType = parseScenario(viewConfig.getScenarioType());

        if (scenarioType == ScenarioType.USER_CHOICE) {
            PlantParams plantParams = PlantParams.withHalfInitialEnergy(
                PlantParams.DEFAULT_PHOTOSYNTHESIS_RATE,
                PlantParams.DEFAULT_MAX_ENERGY);

            HerbivoreParams herbivoreParams = HerbivoreParams.withHalfInitialEnergy(
                HerbivoreParams.DEFAULT_MAX_ENERGY,
                HerbivoreParams.DEFAULT_VIEW_RANGE,
                HerbivoreParams.DEFAULT_REPRODUCTION_THRESHOLD,
                viewConfig.getHerbivoreBirthRate());

            CarnivoreParams carnivoreParams = CarnivoreParams.withHalfInitialEnergy(
                CarnivoreParams.DEFAULT_MAX_ENERGY,
                CarnivoreParams.DEFAULT_VIEW_RANGE,
                CarnivoreParams.DEFAULT_MAX_AGE,
                CarnivoreParams.DEFAULT_REPRODUCTION_THRESHOLD,
                viewConfig.getCarnivoreBirthRate(),
                viewConfig.getCarnivoreDeathRate());

            BaseAnimalParams animalParams = new BaseAnimalParams(
                BaseAnimalParams.DEFAULT_MOVEMENT_SPEED,
                BaseAnimalParams.DEFAULT_ENERGY_DECAY_RATE,
                BaseAnimalParams.DEFAULT_OFFSPRING_FOLLOW_AGE,
                viewConfig.getEnergyEfficiency());

            this.modelConfig = new SimulationConfig(
                viewConfig.getGridSize(),
                    plantParams, herbivoreParams, carnivoreParams, animalParams,
                viewConfig.getPlantCount(),
                viewConfig.getHerbivoreCount(),
                viewConfig.getCarnivoreCount(),
                viewConfig.getPlantCapacityRatio(),
                    5);
        } else {
            this.modelConfig = new SimulationConfig(scenarioType, viewConfig.getGridSize());
        }
        this.engine = new SimulationEngine(this.modelConfig);
    }

    private void initTimer() {
        timer = new Timer(500, e -> stepSimulation());  
    }

    private void bindControls() {
        view.getControlPanel().setOnStart(() -> {
            engine.run();
            timer.start();
            view.getControlPanel().setSimulationRunning(true);
        });

        view.getControlPanel().setOnPause(() -> {
            engine.pause();
            timer.stop();
            view.getControlPanel().setSimulationRunning(false);
        });

        view.getControlPanel().setOnStep(() -> {
            if (!engine.isRunning()) {
                stepSimulation();
            }
        });

        view.getControlPanel().setOnUndo(() -> {
            if (engine.undo()) {
                engine.pause();
                timer.stop();
                view.getControlPanel().setSimulationRunning(false);
                refreshView();
            } else {
                JOptionPane.showMessageDialog(
                        view,
                        "Cannot undo any further.",
                        "Undo",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });

        view.getControlPanel().setOnRedo(() -> {
            if (engine.redo()) {
                engine.pause();
                timer.stop();
                view.getControlPanel().setSimulationRunning(false);
                refreshView();
            } else {
                JOptionPane.showMessageDialog(
                        view,
                        "Cannot redo any further.",
                        "Redo",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });

        view.getControlPanel().setOnReset(() -> {
            timer.stop();
            engine.reset();
            view.getStatsPanel().resetChart();
            view.getEnergyPanel().resetChart();
            view.getControlPanel().setSimulationRunning(false);
            refreshView();
        });

        view.getControlPanel().setOnBack(() -> {
            timer.stop();
            engine.pause();
            view.goBack();
        });
    }

    private void stepSimulation() {
        applyRuntimeSettings();
        engine.step();
        refreshView();
    }

    private void applyRuntimeSettings() {
        int speed = view.getRuntimeSettingsPanel().getSpeed();
        int delay = Math.max(100, 1100 - (speed * 100));
        timer.setDelay(delay);
    }

    private void refreshView() {
        updateViewStats();
        updateGridView();
    }

    private void updateGridView() {
        view.getGridView().renderGrid(engine.getGrid());
    }

    private void updateViewStats() {
        int plants = engine.getPopulationTracker().getCurrentCount("plant");
        int herbivores = engine.getPopulationTracker().getCurrentCount("herbivore");
        int carnivores = engine.getPopulationTracker().getCurrentCount("carnivore");

        view.getStatsPanel().onStatsUpdated(plants, herbivores, carnivores, engine.getTick());

        double plantEnergy = engine.getEnergyTracker().getTotalEnergy(EnergyTracker.LEVEL_PLANT);
        double herbivoreEnergy = engine.getEnergyTracker().getTotalEnergy(EnergyTracker.LEVEL_HERBIVORE);
        double carnivoreEnergy = engine.getEnergyTracker().getTotalEnergy(EnergyTracker.LEVEL_CARNIVORE);

        view.getEnergyPanel().onEnergyUpdated(plantEnergy, herbivoreEnergy, carnivoreEnergy, engine.getTick());
    }
    private ScenarioType parseScenario(String type) {
        if ("Overpopulation".equalsIgnoreCase(type)) return ScenarioType.OVERPOPULATION;
        if ("Extinction".equalsIgnoreCase(type)) return ScenarioType.EXTINCTION;
        if ("Custom".equalsIgnoreCase(type)) return ScenarioType.USER_CHOICE;
        return ScenarioType.BALANCED;
    }
}