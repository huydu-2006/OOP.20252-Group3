package main.java.view.panels.contentpanels;

import main.java.view.panels.CardContainerPanel;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class InfoCardPanel extends CardContainerPanel {

    public InfoCardPanel(String titleText, Color accentColor) {
        super(titleText, accentColor);
    }

    @Override
    protected void applyContainerStyle() {
        setBackground(new Color(34, 40, 49));
        setBorder(new CompoundBorder(
                new LineBorder(new Color(70, 70, 70), 2, true),
                new EmptyBorder(15, 15, 15, 15)
        ));
    }

    @Override
    protected JLabel createTitleLabel(String text, Color accentColor) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 24));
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

    public void addItem(InfoItemPanel item) {
        addToContent(item, 10);
    }
}