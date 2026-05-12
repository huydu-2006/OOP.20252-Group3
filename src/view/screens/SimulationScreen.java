package view.screens;

import view.MainApp;
import view.config.SimulationConfig;
import view.panels.simulationpanels.ControlPanel;
import view.panels.simulationpanels.RuntimeSettingsPanel;
import view.panels.simulationpanels.StatsPanel;

import javax.swing.*;
import java.awt.*;

public class SimulationScreen extends JPanel {

    private MainApp parent;

    private SimulationConfig config;

    private ControlPanel controlPanel;
    private RuntimeSettingsPanel runtimeSettingsPanel;
    private StatsPanel statsPanel;

    public SimulationScreen(
            MainApp parent,
            SimulationConfig config
    ) {

        this.parent = parent;
        this.config = config;

        initComponents();
        initLayout();
        initActions();

        loadMockData();
    }

    private void initComponents() {

        controlPanel = new ControlPanel();

        runtimeSettingsPanel =
                new RuntimeSettingsPanel();

        statsPanel = new StatsPanel();
    }

    private void initLayout() {

        setLayout(new BorderLayout(10, 10));

        // =========================
        // Fake Simulation Area
        // =========================

        JPanel simulationArea = new JPanel();

        simulationArea.setBackground(Color.DARK_GRAY);

        simulationArea.setPreferredSize(
                new Dimension(700, 700)
        );

        simulationArea.setBorder(
                BorderFactory.createTitledBorder(
                        "Simulation Grid"
                )
        );

        // =========================
        // Right Sidebar
        // =========================

        JPanel rightPanel = new JPanel();

        rightPanel.setLayout(
                new BoxLayout(
                        rightPanel,
                        BoxLayout.Y_AXIS
                )
        );

        rightPanel.setPreferredSize(
                new Dimension(300, 700)
        );

        rightPanel.add(controlPanel);

        rightPanel.add(Box.createVerticalStrut(15));

        rightPanel.add(statsPanel);

        rightPanel.add(Box.createVerticalStrut(15));

        rightPanel.add(runtimeSettingsPanel);

        // =========================
        // Add Components
        // =========================

        add(simulationArea, BorderLayout.CENTER);

        add(rightPanel, BorderLayout.EAST);
    }

    private void initActions() {

        controlPanel.setOnStart(() -> {

            JOptionPane.showMessageDialog(
                    this,
                    "Simulation Started"
            );
        });

        controlPanel.setOnPause(() -> {

            JOptionPane.showMessageDialog(
                    this,
                    "Simulation Paused"
            );
        });

        controlPanel.setOnStep(() -> {

            JOptionPane.showMessageDialog(
                    this,
                    "Next Simulation Step"
            );
        });

        controlPanel.setOnReset(() -> {

            JOptionPane.showMessageDialog(
                    this,
                    "Simulation Reset"
            );
        });

        controlPanel.setOnBack(() -> {

            parent.switchScreen(
                    new MainMenuScreen(parent)
            );
        });
    }

    private void loadMockData() {

        statsPanel.updateStats(
                config.getPlantCount(),
                config.getHerbivoreCount(),
                config.getCarnivoreCount(),
                0
        );
    }
}