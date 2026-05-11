// ================================
// ConfigScreen.java
// ================================

package view.screens;

import view.MainApp;
import view.panels.configpanels.ConfigPanel;

import javax.swing.*;
import java.awt.*;

public class ConfigScreen extends JPanel {

    private MainApp parent;
    private ConfigPanel configPanel;

    public ConfigScreen(MainApp parent) {

        this.parent = parent;

        setLayout(new BorderLayout());

        setBackground(new Color(24, 28, 34));

        JLabel title = new JLabel("SIMULATION CONFIGURATION");

        title.setHorizontalAlignment(SwingConstants.CENTER);

        title.setFont(new Font("Arial", Font.BOLD, 30));

        title.setForeground(Color.WHITE);

        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        configPanel = new ConfigPanel();

        JPanel buttonPanel = new JPanel();

        buttonPanel.setBackground(new Color(24, 28, 34));

        JButton startBtn = new JButton("Start Simulation");

        JButton backBtn = new JButton("Back");

        buttonPanel.add(startBtn);

        buttonPanel.add(backBtn);

        add(title, BorderLayout.NORTH);

        add(configPanel, BorderLayout.CENTER);

        add(buttonPanel, BorderLayout.SOUTH);

        startBtn.addActionListener(e -> {

            if (!configPanel.validateInput()) {
                return;
            }

            JOptionPane.showMessageDialog(
                    this,
                    "Configuration Valid!"
            );
        });

        backBtn.addActionListener(e ->
                parent.switchScreen(new MainMenuScreen(parent))
        );
    }
}