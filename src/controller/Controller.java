package controller;

import java.util.List;

import javax.swing.Timer;

import model.organism.Carnivore;
import model.organism.Herbivore;
import model.organism.Organism;
import model.organism.Plant;
import model.engine.ScenarioType;
import model.engine.SimulationConfig;
import model.engine.SimulationEngine;
import view.screens.SimulationScreen;

public class Controller {

    private SimulationEngine engine;
    private SimulationScreen view;
    private view.config.SimulationConfig viewConfig;
    private Timer timer;
    private SimulationConfig modelConfig;

    private double baseCarnBirth;
    private double baseCarnDeath;
    private double baseHerbBirth;
    private double baseHerbDeath;

    public Controller(SimulationScreen view, view.config.SimulationConfig viewConfig) {
        this.view = view;
        this.viewConfig = viewConfig;

        initModel();
        initTimer();
        bindControls();

        updateViewStats();
    }

    private void initModel() {
        // Map the string from the UI to the enum in the Model
        ScenarioType scenarioType = ScenarioType.BALANCED;
        if ("Overpopulation".equalsIgnoreCase(viewConfig.getScenarioType())) {
            scenarioType = ScenarioType.OVERPOPULATION;
        } else if ("Extinction".equalsIgnoreCase(viewConfig.getScenarioType())) {
            scenarioType = ScenarioType.EXTINCTION;
        }

        // Initialize the model config and engine
        this.modelConfig = new SimulationConfig(scenarioType);

        this.baseHerbBirth = modelConfig.getHerbivoreBirthRate();
        this.baseCarnBirth = modelConfig.getCarnivoreBirthRate();
        this.baseHerbDeath = modelConfig.getHerbivoreDeathRate();
        this.baseCarnDeath = modelConfig.getCarnivoreDeathRate();

        this.engine = new SimulationEngine(modelConfig);
    }

    private void initTimer() {
        // base delay of 500ms between ticks
        timer = new Timer(500, e -> stepSimulation());
    }

    private void bindControls() {
        // start button
        view.getControlPanel().setOnStart(() -> {
            engine.run();
            timer.start();
            view.getControlPanel().setSimulationRunning(true);
        });

        // pause button
        view.getControlPanel().setOnPause(() -> {
            engine.pause();
            timer.stop();
            view.getControlPanel().setSimulationRunning(false);
        });

        // step button
        view.getControlPanel().setOnStep(() -> {
            if (!engine.isRunning()) {
                stepSimulation();
            }
        });

        // reset button
        view.getControlPanel().setOnReset(() -> {
            timer.stop();
            engine.reset();
            view.getControlPanel().setSimulationRunning(false);
            updateViewStats();
            view.repaint();
        });
    }

    private void stepSimulation() {
        applyRuntimeSettings();
        engine.step();
        updateViewStats();
        view.repaint();
    }

    private void applyRuntimeSettings() {
        // read speed from the UI slider (1-10)
        int speed = view.getRuntimeSettingsPanel().getSpeed();

        // caculate delay
        int delay = Math.max(100, 1100 - (speed * 100));
        timer.setDelay(delay);

        // adjust the birth&death rate slider
        double birthMult = view.getRuntimeSettingsPanel().getBirthRate();
        double deathMult = view.getRuntimeSettingsPanel().getDeathRate();

        modelConfig.setHerbivoreBirthRate(baseHerbBirth * birthMult);
        modelConfig.setHerbivoreDeathRate(baseHerbDeath * deathMult);

        modelConfig.setCarnivoreBirthRate(baseCarnBirth * birthMult);
        modelConfig.setCarnivoreDeathRate(baseCarnDeath * deathMult);

    }

    private void updateViewStats() {
        int plants = 0;
        int herbivores = 0;
        int carnivores = 0;

        List<Organism> organisms = engine.getGrid().getOrganisms();
        for(Organism o : organisms){
            if(!o.isAlive())continue;
            if(o instanceof Plant)plants++;
            else if(o instanceof Herbivore)herbivores++;
            else if(o instanceof Carnivore)carnivores++;
        }
        view.getStatsPanel().onStatsUpdated(plants, herbivores, carnivores, engine.getTick());
    }
}
