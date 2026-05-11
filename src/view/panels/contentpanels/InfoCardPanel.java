package view.panels.contentpanels;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class InfoCardPanel extends JPanel {

    private JPanel contentPanel;

    public InfoCardPanel(String titleText, Color accentColor) {

        setLayout(new BorderLayout());

        setBackground(new Color(34, 40, 49));

        setBorder(
                new CompoundBorder(
                        new LineBorder(new Color(70, 70, 70), 2, true),
                        new EmptyBorder(15, 15, 15, 15)
                )
        );

        JLabel title = new JLabel(titleText);

        title.setFont(new Font("Arial", Font.BOLD, 24));

        title.setForeground(accentColor);

        title.setBorder(new EmptyBorder(0, 0, 15, 0));

        contentPanel = new JPanel();

        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));

        contentPanel.setBackground(new Color(34, 40, 49));

        add(title, BorderLayout.NORTH);

        add(contentPanel, BorderLayout.CENTER);
    }

    public void addItem(InfoItemPanel item) {

        contentPanel.add(item);

        contentPanel.add(Box.createVerticalStrut(10));
    }
}