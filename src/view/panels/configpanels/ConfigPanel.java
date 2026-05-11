package view.panels.configpanels;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class ConfigPanel extends JPanel {

    private GridSizePanel gridSizePanel;

    private ModeSelectorPanel modeSelectorPanel;

    private CustomConfigPanel customConfigPanel;

    private ScenarioSelectionPanel scenarioPanel;

    private JPanel cardPanel;

    private CardLayout cardLayout;

    public ConfigPanel() {

        setLayout(
                new BoxLayout(
                        this,
                        BoxLayout.Y_AXIS
                )
        );

        setBackground(
                new Color(24, 28, 34)
        );

        setBorder(
                new EmptyBorder(
                        20,
                        40,
                        20,
                        40
                )
        );

        gridSizePanel =
                new GridSizePanel();

        modeSelectorPanel =
                new ModeSelectorPanel();

        customConfigPanel =
                new CustomConfigPanel();

        scenarioPanel =
                new ScenarioSelectionPanel();

        cardLayout =
                new CardLayout();

        cardPanel = new JPanel(cardLayout);

        cardPanel.setOpaque(false);

        cardPanel.add(
                customConfigPanel,
                "CUSTOM"
        );

        cardPanel.add(
                scenarioPanel,
                "SCENARIO"
        );

        SectionPanel gridSection =
                new SectionPanel(
                        "GRID SETTINGS",
                        new Color(33, 150, 243)
                );

        gridSection.addContent(
                gridSizePanel
        );

        SectionPanel modeSection =
                new SectionPanel(
                        "CONFIGURATION MODE",
                        new Color(156, 39, 176)
                );

        modeSection.addContent(
                modeSelectorPanel
        );

        SectionPanel settingsSection =
                new SectionPanel(
                        "SIMULATION SETTINGS",
                        new Color(76, 175, 80)
                );

        settingsSection.addContent(
                cardPanel
        );

        add(gridSection);

        add(Box.createVerticalStrut(20));

        add(modeSection);

        add(Box.createVerticalStrut(20));

        add(settingsSection);

        modeSelectorPanel
                .getCustomButton()
                .addActionListener(e ->
                        cardLayout.show(
                                cardPanel,
                                "CUSTOM"
                        )
                );

        modeSelectorPanel
                .getScenarioButton()
                .addActionListener(e ->
                        cardLayout.show(
                                cardPanel,
                                "SCENARIO"
                        )
                );
    }

    public boolean validateInput() {

        try {

            int gridSize =
                    gridSizePanel.getGridSize();

            if (gridSize < 5 || gridSize > 100) {

                JOptionPane.showMessageDialog(
                        this,
                        "Grid size must be between 5 and 100."
                );

                return false;
            }

            if (modeSelectorPanel.isCustomMode()) {

                int plants =
                        customConfigPanel.getPlantCount();

                int herbivores =
                        customConfigPanel.getHerbivoreCount();

                int carnivores =
                        customConfigPanel.getCarnivoreCount();

                if (plants < 0 ||
                        herbivores < 0 ||
                        carnivores < 0) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Population values cannot be negative."
                    );

                    return false;
                }

                int total =
                        plants +
                        herbivores +
                        carnivores;

                if (total >
                        gridSize * gridSize) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Too many organisms for grid size."
                    );

                    return false;
                }
            }

            return true;

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter valid numeric values."
            );

            return false;
        }
    }
}