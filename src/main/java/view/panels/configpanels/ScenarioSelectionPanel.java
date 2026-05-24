package main.java.view.panels.configpanels;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class ScenarioSelectionPanel extends JPanel {

    private JComboBox<String> scenarioDropdown;

    public ScenarioSelectionPanel() {

        setLayout(new BorderLayout(10, 10));

        setOpaque(false);

        JLabel label = new JLabel("Scenario Type");

        label.setForeground(Color.WHITE);

        label.setFont(new Font("Arial", Font.BOLD, 16));

        scenarioDropdown = new JComboBox<>(new String[]{
                "Balanced",
                "Overpopulation",
                "Extinction"
        });

        styleComboBox();

        add(label, BorderLayout.NORTH);

        add(scenarioDropdown, BorderLayout.CENTER);
    }

    private void styleComboBox() {

        // ===== FONT BOLD cho text hiển thị trong box =====
        scenarioDropdown.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        // ===== màu nền trắng =====
        scenarioDropdown.setBackground(Color.WHITE);

        scenarioDropdown.setForeground(Color.BLACK);

        scenarioDropdown.setFocusable(false);

        // ===== remove ALL border (không viền trong) =====
        scenarioDropdown.setBorder(new EmptyBorder(0, 0, 0, 0));

        // ===== fix height =====
        scenarioDropdown.setPreferredSize(new Dimension(Integer.MAX_VALUE, 40));

        // ===== fix dropdown list + BOLD text trong popup =====
        scenarioDropdown.setRenderer(new DefaultListCellRenderer() {

            @Override
            public Component getListCellRendererComponent(
                    JList<?> list,
                    Object value,
                    int index,
                    boolean isSelected,
                    boolean cellHasFocus
            ) {

                JLabel label = (JLabel) super.getListCellRendererComponent(
                        list, value, index, isSelected, cellHasFocus
                );

                // FONT BOLD cho ALL items trong dropdown
                label.setFont(new Font("Arial", Font.BOLD, 15));

                label.setForeground(Color.BLACK);

                label.setBackground(
                        isSelected ? new Color(220, 220, 220) : Color.WHITE
                );

                label.setOpaque(true);

                label.setHorizontalAlignment(SwingConstants.CENTER);

                return label;
            }
        });

        // ===== fix selected display component (quan trọng) =====
        ((JLabel) scenarioDropdown.getRenderer())
                .setFont(new Font("Arial", Font.BOLD, 16));
    }

    public String getScenarioType() {

        return (String) scenarioDropdown.getSelectedItem();
    }
}