package main.java.view.panels.configpanels;

import javax.swing.*;
import java.awt.*;

public class ModeSelectorPanel extends JPanel {

    private JRadioButton customButton;

    private JRadioButton scenarioButton;

    public ModeSelectorPanel() {

        setLayout(new GridLayout(2, 1, 10, 10));

        setOpaque(false);

        customButton =
                new JRadioButton(
                        "Custom Configuration"
                );

        scenarioButton =
                new JRadioButton(
                        "Scenario Selection"
                );

        customButton.setSelected(true);

        styleRadioButton(customButton);

        styleRadioButton(scenarioButton);

        ButtonGroup group = new ButtonGroup();

        group.add(customButton);

        group.add(scenarioButton);

        add(customButton);

        add(scenarioButton);
    }

    private void styleRadioButton(JRadioButton button) {

        button.setOpaque(false);

        button.setForeground(Color.WHITE);

        button.setFont(new Font("Arial", Font.BOLD, 16));

        button.setFocusPainted(false);

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );
    }

    public boolean isCustomMode() {

        return customButton.isSelected();
    }

    public JRadioButton getCustomButton() {

        return customButton;
    }

    public JRadioButton getScenarioButton() {

        return scenarioButton;
    }
}