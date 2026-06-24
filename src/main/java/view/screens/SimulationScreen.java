package main.java.view.screens;

import java.awt.*;
import javax.swing.*;
import main.java.MainApp;
import main.java.view.config.SimulationConfig;
import main.java.view.panels.simulationpanels.ControlPanel;
import main.java.view.panels.simulationpanels.EnergyPanel;
import main.java.view.panels.simulationpanels.RuntimeSettingsPanel;
import main.java.view.panels.simulationpanels.StatsPanel;
import main.java.view.simulation.GridView;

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

        new main.java.controller.Controller(this, config);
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

    public GridView getGridView() {
        return gridView;
    }

    public ControlPanel getControlPanel() {
        return controlPanel;
    }

    public StatsPanel getStatsPanel() {
        return statsPanel;
    }

    public EnergyPanel getEnergyPanel() {
        return energyPanel;
    }

    public RuntimeSettingsPanel getRuntimeSettingsPanel() {
        return runtimeSettingsPanel;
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