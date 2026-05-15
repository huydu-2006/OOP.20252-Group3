package view.panels;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

/**
 * Abstract base for both InfoCardPanel and SectionPanel.
 * Factory methods are overridden by subclasses — classic polymorphism.
 */
public abstract class CardContainerPanel extends JPanel {

    protected JPanel contentPanel;

    protected CardContainerPanel(String titleText, Color accentColor) {
        setLayout(new BorderLayout());
        applyContainerStyle();

        JLabel titleLabel = createTitleLabel(titleText, accentColor);
        titleLabel.setBorder(getTitleBorder());

        contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(getContentBackground());

        add(titleLabel, BorderLayout.NORTH);
        add(contentPanel, BorderLayout.CENTER);
    }

    protected abstract void applyContainerStyle();
    protected abstract JLabel createTitleLabel(String text, Color accentColor);
    protected abstract Border getTitleBorder();
    protected abstract Color getContentBackground();

    protected void addToContent(Component component, int spacing) {
        contentPanel.add(component);
        contentPanel.add(Box.createVerticalStrut(spacing));
    }

    public JPanel getContentPanel() {
        return contentPanel;
    }
}