package main.java.view.panels.configpanels;

import main.java.view.panels.CardContainerPanel;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class SectionPanel extends CardContainerPanel {

    public SectionPanel(String titleText, Color accentColor) {
        super(titleText, accentColor);
        setMaximumSize(new Dimension(Integer.MAX_VALUE, getPreferredSize().height));
    }

    @Override
    protected void applyContainerStyle() {
        setBackground(new Color(34, 40, 49));
        setBorder(new CompoundBorder(
                new LineBorder(new Color(70, 70, 70), 2, true),
                new EmptyBorder(18, 18, 18, 18)
        ));
    }

    @Override
    protected JLabel createTitleLabel(String text, Color accentColor) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 20));
        label.setForeground(accentColor);
        return label;
    }

    @Override
    protected Border getTitleBorder() {
        return new EmptyBorder(0, 0, 15, 0);
    }

    @Override
    protected Color getContentBackground() {
        return new Color(34, 40, 49);
    }

    public void addContent(Component component) {
        if (component instanceof JComponent) {
            ((JComponent) component).setAlignmentX(Component.LEFT_ALIGNMENT);
        }

        addToContent(component, 12);
        setMaximumSize(new Dimension(Integer.MAX_VALUE, getPreferredSize().height));
    }
}