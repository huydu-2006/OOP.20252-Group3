package main.java.view.screens;

import main.java.view.MainApp;
import main.java.view.config.SimulationConfig;
import main.java.view.interfaces.Configurable;
import main.java.view.interfaces.Validatable;
import main.java.view.panels.configpanels.ConfigPanel;

import javax.swing.*;
import java.awt.*;

public class ConfigScreen extends BaseScreen {

    private ConfigPanel configPanel;

    // Stored as interfaces — polymorphic usage
    private Validatable validatable;
    private Configurable<SimulationConfig> configurable;

    private JButton startBtn;
    private JButton backBtn;

    public ConfigScreen(MainApp parent) {
        super(parent);
        initComponents();
        initLayout();
        initActions();
    }

    @Override
    protected void initComponents() {
        configPanel  = new ConfigPanel();
        validatable  = configPanel;   // ConfigPanel implements Validatable
        configurable = configPanel;   // ConfigPanel implements Configurable<SimulationConfig>

        startBtn = new JButton("Start Simulation");
        backBtn  = new JButton("Back");

        Font buttonFont = new Font("Arial", Font.BOLD, 16);
        startBtn.setFont(buttonFont);
        backBtn.setFont(buttonFont);
    }

    @Override
    protected void initLayout() {
        setLayout(new BorderLayout());

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(startBtn);
        bottomPanel.add(backBtn);

        add(configPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    @Override
    protected void initActions() {
        startBtn.addActionListener(e -> {
            if (!validatable.validateInput()) return;       // polymorphic call via Validatable
            SimulationConfig config = configurable.buildConfig(); // polymorphic call via Configurable
            parent.switchScreen(new SimulationScreen(parent, config));
        });

        backBtn.addActionListener(e -> navigateBack());
    }
}