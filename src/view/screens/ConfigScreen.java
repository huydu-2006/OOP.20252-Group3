package view.screens;

import view.MainApp;
import view.config.SimulationConfig;
import view.panels.configpanels.ConfigPanel;

import javax.swing.*;
import java.awt.*;

public class ConfigScreen extends JPanel {

    private MainApp parent;

    private ConfigPanel configPanel;

    private JButton startBtn;

    private JButton backBtn;

    public ConfigScreen(MainApp parent) {

        this.parent = parent;

        initComponents();

        initLayout();

        initActions();
    }

    private void initComponents() {

        configPanel =
                new ConfigPanel();

        startBtn =
                new JButton("Start Simulation");

        backBtn =
                new JButton("Back");

        Font buttonFont =
                new Font(
                        "Arial",
                        Font.BOLD,
                        16
                );

        startBtn.setFont(buttonFont);

        backBtn.setFont(buttonFont);
    }

    private void initLayout() {

        setLayout(new BorderLayout());

        JPanel bottomPanel =
                new JPanel();

        bottomPanel.add(startBtn);

        bottomPanel.add(backBtn);

        add(configPanel, BorderLayout.CENTER);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void initActions() {

        startBtn.addActionListener(e -> {

            if (!configPanel.validateInput()) {
                return;
            }

            SimulationConfig config =
                    configPanel.buildConfig();

            parent.switchScreen(
                    new SimulationScreen(
                            parent,
                            config
                    )
            );
        });

        backBtn.addActionListener(e ->
                parent.switchScreen(
                        new MainMenuScreen(parent)
                )
        );
    }
}