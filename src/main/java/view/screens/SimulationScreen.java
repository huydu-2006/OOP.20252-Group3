package main.java.view.screens;

import main.java.view.MainApp;
import main.java.view.config.SimulationConfig;
import main.java.view.interfaces.SimulationObserver;
import main.java.view.panels.simulationpanels.ControlPanel;
import main.java.view.panels.simulationpanels.RuntimeSettingsPanel;
import main.java.view.panels.simulationpanels.StatsPanel;
import main.java.view.simulation.GridView;

import javax.swing.*;
import java.awt.*;

public class SimulationScreen extends BaseScreen {

    private final SimulationConfig config;

    private GridView gridView;
    private ControlPanel controlPanel;
    private RuntimeSettingsPanel runtimeSettingsPanel;
    private StatsPanel statsPanel;

    public SimulationScreen(MainApp parent, SimulationConfig config) {
        super(parent);
        this.config = config;
        initComponents();
        initLayout();
        
        //initActions();
        //loadInitialStats();
        
        new main.java.controller.Controller(this, config);
    }

    @Override
    protected void initComponents() {
        gridView             = new GridView(config);
        controlPanel         = new ControlPanel();
        runtimeSettingsPanel = new RuntimeSettingsPanel();
        statsPanel           = new StatsPanel();
    }

    @Override
    protected void initLayout() {
        setLayout(new BorderLayout(10, 10));

        JPanel simulationArea = gridView;
        simulationArea.setPreferredSize(new Dimension(700, 700));

        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setPreferredSize(new Dimension(300, 700));
        rightPanel.add(controlPanel);
        rightPanel.add(Box.createVerticalStrut(15));
        rightPanel.add(statsPanel);
        rightPanel.add(Box.createVerticalStrut(15));
        rightPanel.add(runtimeSettingsPanel);

        add(simulationArea, BorderLayout.CENTER);
        add(rightPanel, BorderLayout.EAST);
    }

    @Override
    protected void initActions() {
        controlPanel.setOnStart(() -> JOptionPane.showMessageDialog(this, "Simulation Started"));
        controlPanel.setOnPause(() -> JOptionPane.showMessageDialog(this, "Simulation Paused"));
        controlPanel.setOnStep(()  -> JOptionPane.showMessageDialog(this, "Next Simulation Step"));
        controlPanel.setOnReset(() -> JOptionPane.showMessageDialog(this, "Simulation Reset"));
        controlPanel.setOnBack(()  -> navigateBack());
    }

    private void loadInitialStats() {
        // Use StatsPanel as a SimulationObserver - interface polymorphism
        SimulationObserver observer = statsPanel;
        observer.onStatsUpdated(
                config.getPlantCount(),
                config.getHerbivoreCount(),
                config.getCarnivoreCount(),
                0
        );
    }

    public ControlPanel getControlPanel(){
        return controlPanel;
    }

    public StatsPanel getStatsPanel(){
        return statsPanel;
    }

    public RuntimeSettingsPanel getRuntimeSettingsPanel(){
        return runtimeSettingsPanel;
    }
}