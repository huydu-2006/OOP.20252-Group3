package main.java.view.panels.simulationpanels;

import main.java.view.simulation.CarnivoreRenderer;
import main.java.view.simulation.HerbivoreRenderer;
import main.java.view.simulation.OrganismRenderer;
import main.java.view.simulation.PlantRenderer;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class RuntimeSettingsPanel extends JPanel {

    private JSlider speedSlider;
    private JLabel speedValueLabel;

    public RuntimeSettingsPanel() {

        initComponents();
        initLayout();
        initListeners();
    }

    private void initComponents() {

        speedSlider =
                new JSlider(1, 10, 5);

        configureSlider(speedSlider, 1);

        speedValueLabel =
                createValueLabel("5");
    }

    private void configureSlider(
            JSlider slider,
            int majorTick
    ) {

        slider.setMajorTickSpacing(majorTick);

        slider.setPaintTicks(true);

        slider.setPaintLabels(true);

        slider.setOpaque(false);

        slider.setPreferredSize(
                new Dimension(260, 55)
        );
    }

    private JLabel createValueLabel(String text) {

        JLabel label =
                new JLabel(text);

        label.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        label.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        15
                )
        );

        label.setPreferredSize(
                new Dimension(70, 35)
        );

        return label;
    }

    private void initLayout() {

        setLayout(
                new BoxLayout(
                        this,
                        BoxLayout.Y_AXIS
                )
        );

        setBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(
                                new Color(120, 120, 120)
                        ),
                        "Runtime Settings"
                )
        );

        setOpaque(false);

        add(Box.createVerticalStrut(15));

        add(createSliderSection(
                "Simulation Speed",
                speedSlider,
                speedValueLabel
        ));

        add(Box.createVerticalStrut(25));

        add(createLegendSection());

        add(Box.createVerticalGlue());
    }

    private JPanel createSliderSection(
            String title,
            JSlider slider,
            JLabel valueLabel
    ) {

        JPanel section =
                new JPanel();

        section.setLayout(
                new BoxLayout(
                        section,
                        BoxLayout.Y_AXIS
                )
        );

        section.setOpaque(false);

        JPanel topRow =
                new JPanel(
                        new BorderLayout()
                );

        topRow.setOpaque(false);

        JLabel titleLabel =
                new JLabel(title);

        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        15
                )
        );

        topRow.add(
                titleLabel,
                BorderLayout.WEST
        );

        topRow.add(
                valueLabel,
                BorderLayout.EAST
        );

        JPanel sliderWrapper =
                new JPanel(
                        new BorderLayout()
                );

        sliderWrapper.setOpaque(false);

        sliderWrapper.setBorder(
                new EmptyBorder(
                        8,
                        10,
                        0,
                        10
                )
        );

        sliderWrapper.add(
                slider,
                BorderLayout.CENTER
        );

        section.add(topRow);

        section.add(sliderWrapper);

        return section;
    }

    private JPanel createLegendSection() {

        JPanel section =
                new JPanel();

        section.setLayout(
                new BoxLayout(
                        section,
                        BoxLayout.Y_AXIS
                )
        );

        section.setOpaque(false);

        JLabel titleLabel =
                new JLabel("Organism Visualization");
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        15
                )
        );

        titleLabel.setBorder(
                new EmptyBorder(
                        0,
                        0,
                        10,
                        0
                )
        );

        section.add(titleLabel);

        section.add(createLegendItem(
                "Plant",
                new PlantRenderer()
        ));

        section.add(Box.createVerticalStrut(8));

        section.add(createLegendItem(
                "Herbivore",
                new HerbivoreRenderer()
        ));

        section.add(Box.createVerticalStrut(8));

        section.add(createLegendItem(
                "Carnivore",
                new CarnivoreRenderer()
        ));

        return section;
    }

    private JPanel createLegendItem(
            String name,
            OrganismRenderer renderer
    ) {

        JPanel row =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.LEFT,
                                10,
                                0
                        )
                );

        row.setOpaque(false);

        JLabel iconLabel =
                new JLabel(
                        new RendererIcon(
                                renderer,
                                36,
                                36
                        )
                );

        JLabel nameLabel =
                new JLabel(name);

        nameLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        row.add(iconLabel);

        row.add(nameLabel);

        return row;
    }

    private static class RendererIcon implements Icon {

        private final OrganismRenderer renderer;

        private final int width;

        private final int height;

        private RendererIcon(
                OrganismRenderer renderer,
                int width,
                int height
        ) {

            this.renderer = renderer;

            this.width = width;

            this.height = height;
        }

        @Override
        public void paintIcon(
                Component component,
                Graphics graphics,
                int x,
                int y
        ) {

            Graphics2D g2d =
                    (Graphics2D) graphics.create();

            g2d.translate(
                    x,
                    y
            );

            renderer.render(
                    g2d,
                    width,
                    height
            );

            g2d.dispose();
        }

        @Override
        public int getIconWidth() {

            return width;
        }

        @Override
        public int getIconHeight() {

            return height;
        }
    }

    private void initListeners() {

        speedSlider.addChangeListener(e ->

                speedValueLabel.setText(
                        String.valueOf(
                                speedSlider.getValue()
                        )
                )
        );

    }

    public int getSpeed() {

        return speedSlider.getValue();
    }

    public double getBirthRate() {

        // Kept for Controller compatibility.
        // Birth Rate slider was removed, so this returns a neutral multiplier.
        return 1.0;
    }
}