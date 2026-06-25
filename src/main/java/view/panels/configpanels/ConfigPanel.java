package main.java.view.panels.configpanels;

import main.java.view.config.SimulationConfig;
import main.java.view.interfaces.Configurable;
import main.java.view.interfaces.Validatable;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class ConfigPanel extends JPanel implements Validatable, Configurable<SimulationConfig> {

    private GridSizePanel gridSizePanel;
    private ModeSelectorPanel modeSelectorPanel;
    private CustomConfigPanel customConfigPanel;
    private ScenarioSelectionPanel scenarioPanel;
    private JPanel cardPanel;
    private CardLayout cardLayout;

    public ConfigPanel() 
    {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(new Color(24, 28, 34));
        setBorder(new EmptyBorder(20, 40, 20, 40));

        gridSizePanel     = new GridSizePanel();
        modeSelectorPanel = new ModeSelectorPanel();
        customConfigPanel = new CustomConfigPanel();
        scenarioPanel     = new ScenarioSelectionPanel();

        cardLayout = new CardLayout();
        cardPanel  = new JPanel(cardLayout);
        cardPanel.setOpaque(false);
        cardPanel.add(customConfigPanel, "CUSTOM");
        cardPanel.add(scenarioPanel, "SCENARIO");

        SectionPanel gridSection = new SectionPanel("GRID SETTINGS", new Color(33, 150, 243));
        gridSection.addContent(gridSizePanel);

        SectionPanel modeSection = new SectionPanel("CONFIGURATION MODE", new Color(156, 39, 176));
        modeSection.addContent(modeSelectorPanel);

        SectionPanel settingsSection = new SectionPanel("SIMULATION SETTINGS", new Color(76, 175, 80));
        settingsSection.addContent(cardPanel);

        add(gridSection);
        add(Box.createVerticalStrut(20));
        add(modeSection);
        add(Box.createVerticalStrut(20));
        add(settingsSection);

        modeSelectorPanel.getCustomButton()  .addActionListener(e -> cardLayout.show(cardPanel, "CUSTOM"));
        modeSelectorPanel.getScenarioButton().addActionListener(e -> cardLayout.show(cardPanel, "SCENARIO"));
    }

    @Override
    public boolean validateInput() {
        try {
            int gridSize = gridSizePanel.getGridSize();

            if (gridSize < 5 || gridSize > 100) {
                JOptionPane.showMessageDialog(this, "Grid size must be between 5 and 100.");
                return false;
            }

            if (modeSelectorPanel.isCustomMode()) {
                int plants     = customConfigPanel.getPlantCount();
                int herbivores = customConfigPanel.getHerbivoreCount();
                int carnivores = customConfigPanel.getCarnivoreCount();
                double plantCapacityRatio = customConfigPanel.getPlantCapacityRatio();
                double herbivoreBirthRate = customConfigPanel.getHerbivoreBirthRate();
                double carnivoreBirthRate = customConfigPanel.getCarnivoreBirthRate();
                double carnivoreDeathRate = customConfigPanel.getCarnivoreDeathRate();
                double energyEfficiency = customConfigPanel.getEnergyEfficiency();

                if (plants < 0 || herbivores < 0 || carnivores < 0) {
                    JOptionPane.showMessageDialog(this, "Population values cannot be negative.");
                    return false;
                }

                if (plants + herbivores + carnivores > gridSize * gridSize) {
                    JOptionPane.showMessageDialog(this, "Too many organisms for grid size.");
                    return false;
                }

                if (plantCapacityRatio <= 0 || plantCapacityRatio > 0.5) {
                    JOptionPane.showMessageDialog(this, "Plants capacity ratio must be between (0, 0.5).");
                    return false;
                }

                if (plants > gridSize * gridSize * plantCapacityRatio) {
                    JOptionPane.showMessageDialog(this, "Too many plants for grid size with this plant capacity ratio.");
                    return false;
                }

                if (herbivoreBirthRate <= 0 || herbivoreBirthRate >= 1) {
                    JOptionPane.showMessageDialog(this, "Herbivore birth rate must be between (0,1).");
                    return false;
                }

                if (carnivoreBirthRate <= 0 ||  carnivoreBirthRate >= 1) {
                    JOptionPane.showMessageDialog(this, "Carnivore birth rate must be between (0,1).");
                    return false;
                }

                if (carnivoreDeathRate <= 0 ||  carnivoreDeathRate >= 1) {
                    JOptionPane.showMessageDialog(this, "Carnivore death rate must be between (0,1).");
                    return false;
                }

                if (energyEfficiency <= 0 || energyEfficiency >= 1) {
                    JOptionPane.showMessageDialog(this, "Energy efficiency must be between (0,1).");
                    return false;
                }

                return true;
            }

            return true;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid numeric values.");
            return false;
        }
    }

    @Override
    public SimulationConfig buildConfig() {
        SimulationConfig config = new SimulationConfig();
        config.setGridSize(gridSizePanel.getGridSize());

        if (modeSelectorPanel.isCustomMode()) {
            config.setPlantCount(customConfigPanel.getPlantCount());
            config.setHerbivoreCount(customConfigPanel.getHerbivoreCount());
            config.setCarnivoreCount(customConfigPanel.getCarnivoreCount());
            config.setPlantCapacityRatio(customConfigPanel.getPlantCapacityRatio());
            config.setHerbivoreBirthRate(customConfigPanel.getHerbivoreBirthRate());
            config.setCarnivoreBirthRate(customConfigPanel.getCarnivoreBirthRate());
            config.setCarnivoreDeathRate(customConfigPanel.getCarnivoreDeathRate());
            config.setEnergyEfficiency(customConfigPanel.getEnergyEfficiency());
            config.setScenarioType("Custom");
        } else {
            config.setScenarioType(scenarioPanel.getScenarioType());
        }

        return config;
    }
}