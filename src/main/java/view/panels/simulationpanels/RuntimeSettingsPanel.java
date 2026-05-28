package main.java.view.panels.simulationpanels;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class RuntimeSettingsPanel extends JPanel {

    private JSlider speedSlider;
    private JSlider birthRateSlider;
    private JSlider deathRateSlider;

    private JLabel speedValueLabel;
    private JLabel birthValueLabel;
    private JLabel deathValueLabel;

    public RuntimeSettingsPanel() {

        initComponents();

        initLayout();

        initListeners();
    }

    private void initComponents() {

        // =========================
        // Sliders
        // =========================

        speedSlider =
                new JSlider(1, 10, 5);

        birthRateSlider =
                new JSlider(0, 200, 100);

        deathRateSlider =
                new JSlider(0, 200, 100);

        configureSlider(speedSlider, 1);

        configureSlider(birthRateSlider, 50);

        configureSlider(deathRateSlider, 50);

        // =========================
        // Value Labels
        // =========================

        speedValueLabel =
                createValueLabel("5");

        birthValueLabel =
                createValueLabel("100%");

        deathValueLabel =
                createValueLabel("100%");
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

        add(createSliderSection(
                "Birth Rate",
                birthRateSlider,
                birthValueLabel
        ));

        add(Box.createVerticalStrut(25));

        add(createSliderSection(
                "Death Rate",
                deathRateSlider,
                deathValueLabel
        ));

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

        // =========================
        // Top Row
        // =========================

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

        // =========================
        // Slider Container
        // =========================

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

        // =========================
        // Assemble
        // =========================

        section.add(topRow);

        section.add(sliderWrapper);

        return section;
    }

    private void initListeners() {

        speedSlider.addChangeListener(e ->

                speedValueLabel.setText(
                        String.valueOf(
                                speedSlider.getValue()
                        )
                )
        );

        birthRateSlider.addChangeListener(e ->

                birthValueLabel.setText(
                        birthRateSlider.getValue() + "%"
                )
        );

        deathRateSlider.addChangeListener(e ->

                deathValueLabel.setText(
                        deathRateSlider.getValue() + "%"
                )
        );
    }

    // =========================
    // Getter Methods
    // =========================

    public int getSpeed() {

        return speedSlider.getValue();
    }

    public double getBirthRate() {

        return birthRateSlider.getValue() / 100.0;
    }

    public double getDeathRate() {

        return deathRateSlider.getValue() / 100.0;
    }
}