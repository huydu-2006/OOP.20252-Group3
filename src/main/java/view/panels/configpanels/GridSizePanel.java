package main.java.view.panels.configpanels;

import javax.swing.*;
import java.awt.*;

public class GridSizePanel extends JPanel {

    private JTextField gridSizeField;

    public GridSizePanel() {

        setLayout(new BorderLayout(10, 10));

        setOpaque(false);

        JLabel label = new JLabel("Grid Size");

        label.setFont(new Font("Arial", Font.BOLD, 16));

        label.setForeground(Color.WHITE);

        gridSizeField = new JTextField("40");

        styleTextField(gridSizeField);

        add(label, BorderLayout.NORTH);

        add(gridSizeField, BorderLayout.CENTER);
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
                        BorderFactory.createEmptyBorder(8, 10, 8, 10)
                )
        );
    }

    public int getGridSize() {

        return Integer.parseInt(gridSizeField.getText());
    }
}