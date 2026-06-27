package view.screens;

import app.MainApp;
import model.grid.IGridRead;
import view.config.SimulationConfig;
import view.panels.simulationpanels.ControlPanel;
import view.panels.simulationpanels.EnergyPanel;
import view.panels.simulationpanels.RuntimeSettingsPanel;
import view.panels.simulationpanels.StatsPanel;
import view.simulation.GridView;

import java.awt.*;
import javax.swing.*;

public class SimulationScreen extends BaseScreen {

    private final SimulationConfig config;

    private GridView gridView;
    private ControlPanel controlPanel;
    private RuntimeSettingsPanel runtimeSettingsPanel;
    private StatsPanel statsPanel;
    private EnergyPanel energyPanel;

    public SimulationScreen(MainApp parent, SimulationConfig config) {
        super(parent);
        this.config = config;
        initComponents();
        initLayout();

        new controller.Controller(this, config);
    }

    @Override
    protected void initComponents() {
        gridView = new GridView(config);
        controlPanel = new ControlPanel();
        runtimeSettingsPanel = new RuntimeSettingsPanel();
        statsPanel = new StatsPanel();
        energyPanel = new EnergyPanel();
    }

    @Override
    protected void initLayout() {
        setLayout(new BorderLayout(10, 10));

        JPanel simulationArea = gridView;
        simulationArea.setPreferredSize(new Dimension(700, 700));

        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setPreferredSize(null);
        rightPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 8));

        controlPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        statsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        energyPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        runtimeSettingsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        controlPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, controlPanel.getPreferredSize().height));
        statsPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, statsPanel.getPreferredSize().height));
        energyPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, energyPanel.getPreferredSize().height));
        runtimeSettingsPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, runtimeSettingsPanel.getPreferredSize().height));

        rightPanel.add(controlPanel);
        rightPanel.add(Box.createVerticalStrut(15));
        rightPanel.add(statsPanel);
        rightPanel.add(Box.createVerticalStrut(15));
        rightPanel.add(energyPanel);
        rightPanel.add(Box.createVerticalStrut(15));
        rightPanel.add(runtimeSettingsPanel);

        ScrollableSidePanel scrollContent = new ScrollableSidePanel(rightPanel);

        JScrollPane rightScrollPane = new JScrollPane(scrollContent);
        rightScrollPane.setBorder(null);
        rightScrollPane.setPreferredSize(new Dimension(320, 0));
        rightScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        rightScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        rightScrollPane.getVerticalScrollBar().setUnitIncrement(16);

        add(simulationArea, BorderLayout.CENTER);
        add(rightScrollPane, BorderLayout.EAST);
    }

    @Override
    protected void initActions() {
    }

    public void goBack() {
        navigateBack();
    }

    public void renderGrid(IGridRead grid) {
        gridView.renderGrid(grid);
    }

    public void updateStats(int plants, int herbivores, int carnivores, int tick) {
        statsPanel.onStatsUpdated(plants, herbivores, carnivores, tick);
    }

    public void updateEnergy(double plantEnergy, double herbivoreEnergy, double carnivoreEnergy, int tick) {
        energyPanel.onEnergyUpdated(plantEnergy, herbivoreEnergy, carnivoreEnergy, tick);
    }

    public void resetStatsChart() {
        statsPanel.resetChart();
    }

    public void resetEnergyChart() {
        energyPanel.resetChart();
    }

    public int getRuntimeSpeed() {
        return runtimeSettingsPanel.getSpeed();
    }

    public void setInitialControlState() {
        controlPanel.setInitialState();
    }

    public void setSimulationRunning(boolean running) {
        controlPanel.setSimulationRunning(running);
    }

    public void setOnStart(Runnable onStart) {
        controlPanel.setOnStart(onStart);
    }

    public void setOnPause(Runnable onPause) {
        controlPanel.setOnPause(onPause);
    }

    public void setOnStep(Runnable onStep) {
        controlPanel.setOnStep(onStep);
    }

    public void setOnUndo(Runnable onUndo) {
        controlPanel.setOnUndo(onUndo);
    }

    public void setOnRedo(Runnable onRedo) {
        controlPanel.setOnRedo(onRedo);
    }

    public void setOnReset(Runnable onReset) {
        controlPanel.setOnReset(onReset);
    }

    public void setOnBack(Runnable onBack) {
        controlPanel.setOnBack(onBack);
    }

    private static class ScrollableSidePanel extends JPanel implements Scrollable {

        private ScrollableSidePanel(JComponent content) {
            setLayout(new BorderLayout());
            add(content, BorderLayout.NORTH);
            setBackground(content.getBackground());
        }

        @Override
        public Dimension getPreferredScrollableViewportSize() {
            return getPreferredSize();
        }

        @Override
        public int getScrollableUnitIncrement(
                Rectangle visibleRect,
                int orientation,
                int direction
        ) {
            return 16;
        }

        @Override
        public int getScrollableBlockIncrement(
                Rectangle visibleRect,
                int orientation,
                int direction
        ) {
            return Math.max(visibleRect.height - 16, 16);
        }

        @Override
        public boolean getScrollableTracksViewportWidth() {
            return true;
        }

        @Override
        public boolean getScrollableTracksViewportHeight() {
            return false;
        }
    }
}