package main.java.view.panels.contentpanels;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class InfoItemPanel extends JPanel {

    public InfoItemPanel(String titleText, String descriptionText, Color accentColor) {

        setLayout(new BorderLayout(10, 5));

        setBackground(new Color(43, 49, 60));

        setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));

        setBorder(
                new CompoundBorder(
                        new MatteBorder(0, 5, 0, 0, accentColor),
                        new EmptyBorder(10, 15, 10, 15)
                )
        );

        JLabel title = new JLabel(titleText);

        title.setFont(new Font("Arial", Font.BOLD, 17));

        title.setForeground(Color.WHITE);

        JLabel description = new JLabel(
                "<html><body style='width:500px'>" +
                        descriptionText +
                        "</body></html>"
        );

        description.setFont(new Font("Arial", Font.PLAIN, 14));

        description.setForeground(new Color(210, 210, 210));

        add(title, BorderLayout.NORTH);

        add(description, BorderLayout.CENTER);
    }
}