package main.java.view.panels.contentpanels;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;


public abstract class ScrollableContentPanel extends JPanel {

    public ScrollableContentPanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(24, 28, 34));

        JPanel container = createContainer(); // container for Purpose,background, etc. cards
        buildContent(container);   // polymorphic dispatch to subclass

        JScrollPane scrollPane = new JScrollPane(container);
        scrollPane.setBorder(null);
        add(scrollPane, BorderLayout.CENTER);
    }

    private JPanel createContainer() { //encapsulated method to create the container panel with consistent styling
        JPanel container = new JPanel();
        container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));
        container.setBackground(new Color(24, 28, 34));
        container.setBorder(new EmptyBorder(20, 20, 20, 20));
        return container;
    }

    protected abstract void buildContent(JPanel container);
}