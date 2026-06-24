package main.java.view.screens;

import main.java.MainApp;
import main.java.view.config.SimulationConfig;
import main.java.view.interfaces.Configurable;
import main.java.view.interfaces.Validatable;
import main.java.view.panels.configpanels.ConfigPanel;

import javax.swing.*;
import java.awt.*;

public class ConfigScreen extends BaseScreen {

    private ConfigPanel configPanel;

    // polymorphic usage
    private Validatable validatable;
    private Configurable<SimulationConfig> configurable;

    private JButton startBtn;
    private JButton backBtn;

    public ConfigScreen(MainApp parent) {
        super(parent);
        initComponents();
        initLayout();
        initActions();
    }

    @Override
    protected void initComponents() {
        configPanel  = new ConfigPanel();
        validatable  = configPanel;
        configurable = configPanel;

        startBtn = new JButton("Start Simulation");
        backBtn  = new JButton("Back");

        Font buttonFont = new Font("Arial", Font.BOLD, 16);
        startBtn.setFont(buttonFont);
        backBtn.setFont(buttonFont);
    }

    @Override
    protected void initLayout() {
        setLayout(new BorderLayout());

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(startBtn);
        bottomPanel.add(backBtn);

        ScrollableContentPanel scrollContent = new ScrollableContentPanel(configPanel);

        JScrollPane scrollPane = new JScrollPane(scrollContent);
        scrollPane.setBorder(null);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    @Override
    protected void initActions() {
        startBtn.addActionListener(e -> {
            if (!validatable.validateInput()) return;
            SimulationConfig config = configurable.buildConfig();
            parent.switchScreen(new SimulationScreen(parent, config));
        });

        backBtn.addActionListener(e -> navigateBack());
    }

    private static class ScrollableContentPanel extends JPanel implements Scrollable {

        private ScrollableContentPanel(JComponent content) {
            setLayout(new BorderLayout());
            add(content, BorderLayout.CENTER);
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