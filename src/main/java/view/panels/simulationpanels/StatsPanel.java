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

public class StatsPanel extends JPanel implements SimulationObserver {
    private JLabel plantLabel;
    private JLabel herbivoreLabel;
    private JLabel carnivoreLabel;
    private JLabel tickLabel;

    private final XYSeries plantSeries;
    private final XYSeries herbivoreSeries;
    private final XYSeries carnivoreSeries;
    private JDialog chartDialog;

    public StatsPanel() {
        this.plantSeries     = new XYSeries("Plant");
        this.herbivoreSeries = new XYSeries("Herbivore");
        this.carnivoreSeries = new XYSeries("Carnivore");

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
        setLayout(new BorderLayout(5, 8));

        JPanel labelPanel = new JPanel(new GridLayout(4, 1, 5, 5));
        labelPanel.add(plantLabel);
        labelPanel.add(herbivoreLabel);
        labelPanel.add(carnivoreLabel);
        labelPanel.add(tickLabel);

        // Nút mở popup chart
        JButton btnChart = new JButton("Population Chart");
        btnChart.setFont(new Font("Arial", Font.BOLD, 13));
        btnChart.addActionListener(e -> openChartDialog());

        add(labelPanel,  BorderLayout.CENTER);
        add(btnChart,    BorderLayout.SOUTH);
    }

    @Override
    public void onStatsUpdated(int plants, int herbivores, int carnivores, int tick) {
        plantLabel.setText("Plants: " + plants);
        herbivoreLabel.setText("Herbivores: " + herbivores);
        carnivoreLabel.setText("Carnivores: " + carnivores);
        tickLabel.setText("Tick: " + tick);

        plantSeries.addOrUpdate(tick, plants);
        herbivoreSeries.addOrUpdate(tick, herbivores);
        carnivoreSeries.addOrUpdate(tick, carnivores);
    }

    @Override
    public void onEnergyUpdated(double plantEnergy, double herbivoreEnergy, double carnivoreEnergy, int tick) {}

    public void resetChart() {
        plantSeries.clear();
        herbivoreSeries.clear();
        carnivoreSeries.clear();
    }

    private void openChartDialog() {
        if (chartDialog == null) {
            Frame parent = (Frame) SwingUtilities.getWindowAncestor(this);
            chartDialog = new JDialog(parent, "Population Chart", false);
            chartDialog.setSize(600, 400);
            chartDialog.setLocationRelativeTo(parent);
            chartDialog.setDefaultCloseOperation(JDialog.HIDE_ON_CLOSE);
            chartDialog.setContentPane(buildChart());
        }
        chartDialog.setVisible(true);
    }

    private ChartPanel buildChart() {
        XYSeriesCollection dataset = new XYSeriesCollection();
        dataset.addSeries(plantSeries);
        dataset.addSeries(herbivoreSeries);
        dataset.addSeries(carnivoreSeries);

        JFreeChart chart = ChartFactory.createXYLineChart( "Population Over Time", "Tick", "Count",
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
}
