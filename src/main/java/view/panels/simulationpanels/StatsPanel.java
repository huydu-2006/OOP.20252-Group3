package main.java.view.panels.simulationpanels;

import main.java.view.interfaces.SimulationObserver;

import javax.swing.*;
import java.awt.*;

public class StatsPanel extends JPanel implements SimulationObserver {

    private JLabel plantLabel;
    private JLabel herbivoreLabel;
    private JLabel carnivoreLabel;
    private JLabel tickLabel;

    public StatsPanel() {
        initComponents();
        initLayout();
    }

    private void initComponents() {
        plantLabel     = new JLabel("Plants: 0");
        herbivoreLabel = new JLabel("Herbivores: 0");
        carnivoreLabel = new JLabel("Carnivores: 0");
        tickLabel      = new JLabel("Tick: 0");

        Font font = new Font("Arial", Font.BOLD, 16);
        plantLabel.setFont(font);
        herbivoreLabel.setFont(font);
        carnivoreLabel.setFont(font);
        tickLabel.setFont(font);
    }

    private void initLayout() {
        setBorder(BorderFactory.createTitledBorder("Statistics"));
        setLayout(new GridLayout(4, 1, 5, 5));
        add(plantLabel);
        add(herbivoreLabel);
        add(carnivoreLabel);
        add(tickLabel);
    }

    /** Implements SimulationObserver — called polymorphically from SimulationScreen */
    @Override
    public void onStatsUpdated(int plants, int herbivores, int carnivores, int tick) {
        plantLabel.setText("Plants: " + plants);
        herbivoreLabel.setText("Herbivores: " + herbivores);
        carnivoreLabel.setText("Carnivores: " + carnivores);
        tickLabel.setText("Tick: " + tick);
    }
}