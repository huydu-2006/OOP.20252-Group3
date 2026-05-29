package main.java.controller;

import java.util.List;

import javax.swing.JOptionPane;
import javax.swing.Timer;

import main.java.model.organism.Carnivore;
import main.java.model.organism.Herbivore;
import main.java.model.organism.Organism;
import main.java.model.organism.Plant;
import main.java.model.engine.ScenarioType;
import main.java.model.engine.SimulationConfig;
import main.java.model.engine.SimulationEngine;
import main.java.view.screens.SimulationScreen;

public class Controller {

    private SimulationEngine engine;
    private SimulationScreen view;
    private main.java.view.config.SimulationConfig viewConfig;
    private Timer timer;
    private SimulationConfig modelConfig;

    private double baseCarnBirth;
    private double baseCarnDeath;
    private double baseHerbBirth;
    private double baseHerbDeath;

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
        }

        this.modelConfig = new SimulationConfig(scenarioType);

        this.baseHerbBirth = modelConfig.getHerbivoreBirthRate();
        this.baseCarnBirth = modelConfig.getCarnivoreBirthRate();
        this.baseHerbDeath = modelConfig.getHerbivoreDeathRate();
        this.baseCarnDeath = modelConfig.getCarnivoreDeathRate();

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
                refreshView();
            } else {
                JOptionPane.showMessageDialog(
                        view,
                        "Cannot undo any further.",
                        "Undo",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        view.getControlPanel().setOnRedo(() -> {
            if (engine.redo()) {
                refreshView();
            } else {
                JOptionPane.showMessageDialog(
                        view,
                        "Cannot redo any further.",
                        "Redo",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        view.getControlPanel().setOnReset(() -> {
            timer.stop();
            engine.reset();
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
        double deathMult = view.getRuntimeSettingsPanel().getDeathRate();

        modelConfig.setHerbivoreBirthRate(baseHerbBirth * birthMult);
        modelConfig.setHerbivoreDeathRate(baseHerbDeath * deathMult);

        modelConfig.setCarnivoreBirthRate(baseCarnBirth * birthMult);
        modelConfig.setCarnivoreDeathRate(baseCarnDeath * deathMult);
    }

    private void refreshView() {
        updateViewStats();
        updateGridView();
    }

    private void updateGridView() {
        view.getGridView().renderGrid(engine.getGrid());
    }

    private void updateViewStats() {
        int plants = 0;
        int herbivores = 0;
        int carnivores = 0;

        List<Organism> organisms = engine.getGrid().getOrganisms();

        for (Organism organism : organisms) {
            if (!organism.isAlive()) {
                continue;
            }

            if (organism instanceof Plant) {
                plants++;
            } else if (organism instanceof Herbivore) {
                herbivores++;
            } else if (organism instanceof Carnivore) {
                carnivores++;
            }
        }

        view.getStatsPanel().onStatsUpdated(plants, herbivores, carnivores, engine.getTick());
    }
}