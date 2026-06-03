package main.java.view.panels.simulationpanels;

import main.java.view.interfaces.SimulationObserver;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.plot.XYPlot;
import org.jfree.chart.renderer.xy.XYLineAndShapeRenderer;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;

import javax.swing.*;
import java.awt.*;

public class EnergyPanel extends JPanel implements SimulationObserver {
    private JLabel plantEnergyLabel;
    private JLabel herbivoreEnergyLabel;
    private JLabel carnivoreEnergyLabel;
    private JLabel healthLabel;

    private final XYSeries plantEnergySeries;
    private final XYSeries herbivoreEnergySeries;
    private final XYSeries carnivoreEnergySeries;

    private JDialog chartDialog;

    public EnergyPanel() {
        this.plantEnergySeries     = new XYSeries("Plant Energy");
        this.herbivoreEnergySeries = new XYSeries("Herbivore Energy");
        this.carnivoreEnergySeries = new XYSeries("Carnivore Energy");

        initComponents();
        initLayout();
    }

    private void initComponents() {
        plantEnergyLabel     = new JLabel("Plant Energy: 0.0");
        herbivoreEnergyLabel = new JLabel("Herbivore Energy: 0.0");
        carnivoreEnergyLabel = new JLabel("Carnivore Energy: 0.0");
        healthLabel          = new JLabel("Ecosystem Health: -");

        Font font = new Font("Arial", Font.BOLD, 15);
        plantEnergyLabel.setFont(font);
        herbivoreEnergyLabel.setFont(font);
        carnivoreEnergyLabel.setFont(font);

        Font healthFont = new Font("Arial", Font.BOLD, 15);
        healthLabel.setFont(healthFont);
        healthLabel.setForeground(new Color(24, 95, 165));
    }

    private void initLayout() {
        setBorder(BorderFactory.createTitledBorder("Energy Statistics"));
        setLayout(new BorderLayout(5, 8));

        JPanel labelPanel = new JPanel(new GridLayout(4, 1, 5, 5));
        labelPanel.add(plantEnergyLabel);
        labelPanel.add(herbivoreEnergyLabel);
        labelPanel.add(carnivoreEnergyLabel);
        labelPanel.add(healthLabel);

        // Nút mở popup chart
        JButton btnChart = new JButton("Energy Chart");
        btnChart.setFont(new Font("Arial", Font.BOLD, 13));
        btnChart.addActionListener(e -> openChartDialog());

        add(labelPanel, BorderLayout.CENTER);
        add(btnChart,   BorderLayout.SOUTH);
    }

    @Override
    public void onEnergyUpdated(double plantEnergy, double herbivoreEnergy, double carnivoreEnergy, int tick) {
        plantEnergyLabel.setText(String.format("Plant Energy: %.1f", plantEnergy));
        herbivoreEnergyLabel.setText(String.format("Herbivore Energy: %.1f", herbivoreEnergy));
        carnivoreEnergyLabel.setText(String.format("Carnivore Energy: %.1f", carnivoreEnergy));

        double health = calcHealth(plantEnergy, herbivoreEnergy, carnivoreEnergy);
        healthLabel.setText(String.format("Ecosystem Health: %.0f%%", health * 100));
        healthLabel.setForeground(healthColor(health));

        plantEnergySeries.addOrUpdate(tick, plantEnergy);
        herbivoreEnergySeries.addOrUpdate(tick, herbivoreEnergy);
        carnivoreEnergySeries.addOrUpdate(tick, carnivoreEnergy);
    }

    @Override
    public void onStatsUpdated(int plants, int herbivores, int carnivores, int tick) {}

    public void resetChart() {
        plantEnergySeries.clear();
        herbivoreEnergySeries.clear();
        carnivoreEnergySeries.clear();
        plantEnergyLabel.setText("Plant Energy: 0.0");
        herbivoreEnergyLabel.setText("Herbivore Energy: 0.0");
        carnivoreEnergyLabel.setText("Carnivore Energy: 0.0");
        healthLabel.setText("Ecosystem Health: -");
        healthLabel.setForeground(new Color(24, 95, 165));
    }

    private void openChartDialog() {
        if (chartDialog == null) {
            Frame parent = (Frame) SwingUtilities.getWindowAncestor(this);
            chartDialog = new JDialog(parent, "Energy Chart", false);
            chartDialog.setSize(600, 400);
            chartDialog.setLocationRelativeTo(parent);
            chartDialog.setDefaultCloseOperation(JDialog.HIDE_ON_CLOSE);
            chartDialog.setContentPane(buildChart());
        }
        chartDialog.setVisible(true);
    }

    private ChartPanel buildChart() {
        XYSeriesCollection dataset = new XYSeriesCollection();
        dataset.addSeries(plantEnergySeries);
        dataset.addSeries(herbivoreEnergySeries);
        dataset.addSeries(carnivoreEnergySeries);

        JFreeChart chart = ChartFactory.createXYLineChart("Energy Over Time", "Tick", "Total Energy",
                dataset, PlotOrientation.VERTICAL, true, false, false
        );
        styleChart(chart);
        return new ChartPanel(chart);
    }

    private void styleChart(JFreeChart chart) {
        chart.setBackgroundPaint(Color.WHITE);
        XYPlot plot = chart.getXYPlot();
        plot.setBackgroundPaint(new Color(245, 245, 245));
        plot.setDomainGridlinePaint(Color.LIGHT_GRAY);
        plot.setRangeGridlinePaint(Color.LIGHT_GRAY);

        XYLineAndShapeRenderer renderer = new XYLineAndShapeRenderer();
        renderer.setSeriesPaint(0, new Color(59, 109, 17));
        renderer.setSeriesPaint(1, new Color(24, 95, 165));
        renderer.setSeriesPaint(2, new Color(163, 45, 45));
        renderer.setSeriesShapesVisible(0, false);
        renderer.setSeriesShapesVisible(1, false);
        renderer.setSeriesShapesVisible(2, false);
        renderer.setSeriesStroke(0, new BasicStroke(2.0f));
        renderer.setSeriesStroke(1, new BasicStroke(2.0f));
        renderer.setSeriesStroke(2, new BasicStroke(2.0f));
        plot.setRenderer(renderer);
    }

    private double calcHealth(double plant, double herb, double carn) {
        if (plant <= 0) return 0.0;

        double herbRatio = herb / plant;
        double carnRatio = herb <= 0 ? 0 : carn / herb;

        double herbScore = 1.0 - Math.min(Math.abs(herbRatio - 0.10) / 0.50, 1.0);
        double carnScore = 1.0 - Math.min(Math.abs(carnRatio - 0.10) / 0.50, 1.0);
        return (herbScore + carnScore) / 2.0;
    }

    private Color healthColor(double health) {
        if (health >= 0.7) return new Color(59, 109, 17);
        if (health >= 0.4) return new Color(180, 120, 0);
        return new Color(163, 45, 45);
    }
}
