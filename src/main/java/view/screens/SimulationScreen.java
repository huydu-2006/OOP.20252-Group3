package main.java.view.screens;

import java.awt.*;
import javax.swing.*;
import main.java.MainApp;
import main.java.view.config.SimulationConfig;
import main.java.view.panels.simulationpanels.ControlPanel;
import main.java.view.panels.simulationpanels.EnergyPanel;
import main.java.view.panels.simulationpanels.RuntimeSettingsPanel;
import main.java.view.panels.simulationpanels.StatsPanel;
import main.java.view.simulation.GridView;

public class SimulationScreen extends BaseScreen {

    private final SimulationConfig config;

    private GridView gridView;
    private ControlPanel controlPanel;
    private RuntimeSettingsPanel runtimeSettingsPanel;
    private StatsPanel statsPanel;
    private EnergyPanel energyPanel;

    public SimulationScreen(MainApp parent, SimulationConfig config) {
        super(parent);
        this.config = config;
        initComponents();
        initLayout();

        new main.java.controller.Controller(this, config);
    }

    @Override
    protected void initComponents() {
        gridView = new GridView(config);
        controlPanel = new ControlPanel();
        runtimeSettingsPanel = new RuntimeSettingsPanel();
        statsPanel = new StatsPanel();
        energyPanel = new EnergyPanel();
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
        rightPanel.add(energyPanel);
        rightPanel.add(Box.createVerticalStrut(15));

        rightPanel.add(runtimeSettingsPanel);

        add(simulationArea, BorderLayout.CENTER);
        add(rightPanel, BorderLayout.EAST);
    }

    @Override
    protected void initActions() {
    }

    public void goBack() {
        navigateBack();
    }

    public GridView getGridView() {
        return gridView;
    }

    public ControlPanel getControlPanel() {
        return controlPanel;
    }

    public StatsPanel getStatsPanel() {
        return statsPanel;
    }

    public EnergyPanel getEnergyPanel() {
        return energyPanel;
    }

    public RuntimeSettingsPanel getRuntimeSettingsPanel() {
        return runtimeSettingsPanel;
    }
}