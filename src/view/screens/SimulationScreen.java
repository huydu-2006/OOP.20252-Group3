package view.screens;

import view.MainApp;
import view.config.SimulationConfig;
import view.interfaces.SimulationObserver;
import view.panels.simulationpanels.ControlPanel;
import view.panels.simulationpanels.RuntimeSettingsPanel;
import view.panels.simulationpanels.StatsPanel;

import javax.swing.*;
import java.awt.*;

public class SimulationScreen extends BaseScreen {

    private final SimulationConfig config;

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
        
        new controller.Controller(this, config);
    }

    @Override
    protected void initComponents() {
        controlPanel         = new ControlPanel();
        runtimeSettingsPanel = new RuntimeSettingsPanel();
        statsPanel           = new StatsPanel();
    }

    @Override
    protected void initLayout() {
        setLayout(new BorderLayout(10, 10));

        JPanel simulationArea = new JPanel();
        simulationArea.setBackground(Color.DARK_GRAY);
        simulationArea.setPreferredSize(new Dimension(700, 700));
        simulationArea.setBorder(BorderFactory.createTitledBorder("Simulation Grid"));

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
        // Use StatsPanel as a SimulationObserver — interface polymorphism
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