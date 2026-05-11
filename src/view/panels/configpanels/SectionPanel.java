package view.panels.configpanels;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class SectionPanel extends JPanel {

    private JPanel contentPanel;

    public SectionPanel(String titleText, Color accentColor) {

        setLayout(new BorderLayout());

        setBackground(new Color(34, 40, 49));

        setBorder(
                new CompoundBorder(
                        new LineBorder(new Color(70, 70, 70), 2, true),
                        new EmptyBorder(18, 18, 18, 18)
                )
        );

        setMaximumSize(new Dimension(Integer.MAX_VALUE, 220));

        JLabel titleLabel = new JLabel(titleText);

        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));

        titleLabel.setForeground(accentColor);

        titleLabel.setBorder(new EmptyBorder(0, 0, 15, 0));

        contentPanel = new JPanel();

        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));

        contentPanel.setBackground(new Color(34, 40, 49));

        add(titleLabel, BorderLayout.NORTH);

        add(contentPanel, BorderLayout.CENTER);
    }

    public void addContent(Component component) {

    if (component instanceof JComponent) {

        ((JComponent) component).setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    contentPanel.add(component);

    contentPanel.add(Box.createVerticalStrut(12));
    }
    
    public JPanel getContentPanel() {

        return contentPanel;
    }
}