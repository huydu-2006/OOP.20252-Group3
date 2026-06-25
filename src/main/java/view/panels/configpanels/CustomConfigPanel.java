package main.java.view.panels.configpanels;

import javax.swing.*;
import java.awt.*;

public class CustomConfigPanel extends JPanel {

    private JTextField plantField;

    private JTextField herbivoreField;

    private JTextField carnivoreField;

    private JTextField plantCapacityRatioField;

    private JTextField herbivoreBirthRateField;

    private JTextField carnivoreBirthRateField;

    private JTextField energyEfficiencyField;

    private JTextField carnivoreDeathRateField;

    public CustomConfigPanel() {

        setLayout(new GridLayout(8, 2, 15, 15));

        setOpaque(false);

        plantField = new JTextField("50");

        herbivoreField = new JTextField("20");

        carnivoreField = new JTextField("10");

        plantCapacityRatioField = new JTextField("0.1");

        herbivoreBirthRateField = new JTextField("0.7");

        carnivoreBirthRateField = new JTextField("0.2");

        carnivoreDeathRateField = new JTextField("0.025");

        energyEfficiencyField = new JTextField("0.1");

        styleTextField(plantField);

        styleTextField(herbivoreField);

        styleTextField(carnivoreField);

        styleTextField(plantCapacityRatioField);

        styleTextField(herbivoreBirthRateField);

        styleTextField(carnivoreBirthRateField);

        styleTextField(carnivoreDeathRateField);

        styleTextField(energyEfficiencyField);
        add(createLabel("Plant Population"));

        add(plantField);

        add(createLabel("Herbivore Population"));

        add(herbivoreField);

        add(createLabel("Carnivore Population"));

        add(carnivoreField);

        add(createLabel("Plant Capacity Ratio"));

        add(plantCapacityRatioField);

        add(createLabel("Herbivore Birth Rate"));

        add(herbivoreBirthRateField);

        add(createLabel("Carnivore Birth Rate"));

        add(carnivoreBirthRateField);

        add(createLabel("Carnivore Death Rate"));

        add(carnivoreDeathRateField);

        add(createLabel("Energy Efficiency"));

        add(energyEfficiencyField);
    }

    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);

        label.setForeground(Color.WHITE);

        label.setFont(new Font("Arial", Font.BOLD, 16));

        return label;
    }

    private void styleTextField(JTextField field) {

        field.setFont(new Font("Arial", Font.PLAIN, 16));

        field.setBackground(new Color(50, 56, 66));

        field.setForeground(Color.WHITE);

        field.setCaretColor(Color.WHITE);

        field.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(90, 90, 90),
                                1,
                                true
                        ),
                        BorderFactory.createEmptyBorder(
                                8,
                                10,
                                8,
                                10
                        )
                )
        );
    }

    public int getPlantCount() {

        return Integer.parseInt(
                plantField.getText()
        );
    }

    public int getHerbivoreCount() {

        return Integer.parseInt(
                herbivoreField.getText()
        );
    }

    public int getCarnivoreCount() {

        return Integer.parseInt(
                carnivoreField.getText()
        );
    }

    public double getPlantCapacityRatio() {
        return Double.parseDouble(
                plantCapacityRatioField.getText()
        );
    }

    public double getHerbivoreBirthRate() {
        return Double.parseDouble(
                herbivoreBirthRateField.getText()
        );
    }

    public double getCarnivoreBirthRate() {
        return Double.parseDouble(
                carnivoreBirthRateField.getText()
        );
    }

    public double getCarnivoreDeathRate() {
        return Double.parseDouble(
                carnivoreDeathRateField.getText()
        );
    }
    public double getEnergyEfficiency() {
        return Double.parseDouble(
                energyEfficiencyField.getText()
        );
    }
}