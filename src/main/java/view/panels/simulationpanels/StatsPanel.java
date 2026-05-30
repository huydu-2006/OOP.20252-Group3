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

    public StatsPanel() {
        // Khởi tạo series trước khi gọi init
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
        setLayout(new BorderLayout(5, 5));

        JPanel labelPanel = new JPanel(new GridLayout(4, 1, 5, 5));
        labelPanel.add(plantLabel);
        labelPanel.add(herbivoreLabel);
        labelPanel.add(carnivoreLabel);
        labelPanel.add(tickLabel);

        ChartPanel chartPanel = buildChart();
        chartPanel.setPreferredSize(new Dimension(400, 220));

        add(labelPanel, BorderLayout.NORTH);
        add(chartPanel, BorderLayout.CENTER);
    }

    /** Implements SimulationObserver — called polymorphically from SimulationScreen */
    @Override
    public void onStatsUpdated(int plants, int herbivores, int carnivores, int tick) {
        // Cập nhật labels (giữ nguyên như cũ)
        plantLabel.setText("Plants: " + plants);
        herbivoreLabel.setText("Herbivores: " + herbivores);
        carnivoreLabel.setText("Carnivores: " + carnivores);
        tickLabel.setText("Tick: " + tick);

        // Cập nhật chart — thêm điểm mới tại tick hiện tại
        plantSeries.addOrUpdate(tick, plants);
        herbivoreSeries.addOrUpdate(tick, herbivores);
        carnivoreSeries.addOrUpdate(tick, carnivores);
    }

    /** Xóa chart khi reset simulation */
    public void resetChart() {
        plantSeries.clear();
        herbivoreSeries.clear();
        carnivoreSeries.clear();
    }

    private ChartPanel buildChart() {
        XYSeriesCollection dataset = new XYSeriesCollection();
        dataset.addSeries(plantSeries);
        dataset.addSeries(herbivoreSeries);
        dataset.addSeries(carnivoreSeries);

        JFreeChart chart = ChartFactory.createXYLineChart(
                "Population Over Time",
                "Tick",
                "Count",
                dataset,
                PlotOrientation.VERTICAL,
                true,   // legend
                false,
                false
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
        renderer.setSeriesPaint(0, new Color(59, 109, 17));   // Plant — xanh lá
        renderer.setSeriesPaint(1, new Color(24, 95, 165));   // Herbivore — xanh dương
        renderer.setSeriesPaint(2, new Color(163, 45, 45));   // Carnivore — đỏ
        renderer.setSeriesShapesVisible(0, false);
        renderer.setSeriesShapesVisible(1, false);
        renderer.setSeriesShapesVisible(2, false);
        renderer.setSeriesStroke(0, new BasicStroke(2.0f));
        renderer.setSeriesStroke(1, new BasicStroke(2.0f));
        renderer.setSeriesStroke(2, new BasicStroke(2.0f));

        plot.setRenderer(renderer);
    }
}