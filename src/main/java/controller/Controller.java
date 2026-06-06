package main.java.controller;

import javax.swing.JOptionPane;
import javax.swing.Timer;
import main.java.model.engine.ScenarioType;
import main.java.model.engine.SimulationConfig;
import main.java.model.engine.SimulationEngine;
import main.java.model.tracker.EnergyTracker;
import main.java.view.screens.SimulationScreen;

public class Controller {
    private SimulationEngine engine;
    private SimulationScreen view;
    private main.java.view.config.SimulationConfig viewConfig;
    private Timer timer;
    private SimulationConfig modelConfig;

    private double baseCarnBirth;
    private double baseHerbBirth;

    public Controller(SimulationScreen view, main.java.view.config.SimulationConfig viewConfig) {
        this.view = view;
        this.viewConfig = viewConfig;

        initModel();
        initTimer();
        bindControls();

        refreshView();
    }

    private void initModel() {
        ScenarioType scenarioType = ScenarioType.BALANCED;

        if ("Overpopulation".equalsIgnoreCase(viewConfig.getScenarioType())) {
            scenarioType = ScenarioType.OVERPOPULATION;
        } else if ("Extinction".equalsIgnoreCase(viewConfig.getScenarioType())) {
            scenarioType = ScenarioType.EXTINCTION;
        } else if ("Custom".equalsIgnoreCase(viewConfig.getScenarioType())) {
            scenarioType = ScenarioType.USER_CHOICE;
        }

        this.modelConfig = new SimulationConfig(scenarioType);

        this.modelConfig.setGridSize(viewConfig.getGridSize());

        if (scenarioType == ScenarioType.USER_CHOICE) {
            this.modelConfig.setInitialPlants(viewConfig.getPlantCount());
            this.modelConfig.setInitialHerbivores(viewConfig.getHerbivoreCount());
            this.modelConfig.setInitialCarnivores(viewConfig.getCarnivoreCount());
            this.modelConfig.setPlantCapacityRatio(viewConfig.getPlantCapacityRatio());
            this.modelConfig.setHerbivoreBirthRate(viewConfig.getHerbivoreBirthRate());
            this.modelConfig.setCarnivoreBirthRate(viewConfig.getCarnivoreBirthRate());
            this.modelConfig.setCarnivoreDeathRate(viewConfig.getCarnivoreDeathRate());
            this.modelConfig.setEnergyEfficiency(viewConfig.getEnergyEfficiency());
        }
        this.baseCarnBirth=modelConfig.getCarnivoreBirthRate();
        this.baseHerbBirth=modelConfig.getHerbivoreBirthRate();
        this.engine = new SimulationEngine(modelConfig);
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

        double birthMult = view.getRuntimeSettingsPanel().getBirthRate();

        double infinitesimal = 1e-9;
        modelConfig.setHerbivoreBirthRate(Math.clamp(baseHerbBirth * birthMult, 0 + infinitesimal, 1 - infinitesimal));
        modelConfig.setCarnivoreBirthRate(Math.clamp(baseCarnBirth * birthMult, 0 + infinitesimal, 1 - infinitesimal));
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
}