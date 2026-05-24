package main.java.view.panels.configpanels;

import javax.swing.*;
import java.awt.*;

public class CustomConfigPanel extends JPanel {

    private JTextField plantField;

    private JTextField herbivoreField;

    private JTextField carnivoreField;

    public CustomConfigPanel() {

        setLayout(new GridLayout(3, 2, 15, 15));

        setOpaque(false);

        plantField = new JTextField("50");

        herbivoreField = new JTextField("20");

        carnivoreField = new JTextField("10");

        styleTextField(plantField);

        styleTextField(herbivoreField);

        styleTextField(carnivoreField);

        add(createLabel("Plant Population"));

        add(plantField);

        add(createLabel("Herbivore Population"));

        add(herbivoreField);

        add(createLabel("Carnivore Population"));

        add(carnivoreField);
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
}