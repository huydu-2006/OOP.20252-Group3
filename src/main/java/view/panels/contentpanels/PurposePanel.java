package main.java.view.panels.contentpanels;

import javax.swing.*;
import java.awt.*;

public class PurposePanel extends ScrollableContentPanel {

    @Override
    protected void buildContent(JPanel container) {
        InfoCardPanel goalsCard = new InfoCardPanel("PROJECT GOALS", new Color(0, 188, 212));
        goalsCard.addItem(new InfoItemPanel("Ecosystem Simulation", "Demonstrate interactions between organisms within a food chain.", new Color(0, 188, 212)));
        goalsCard.addItem(new InfoItemPanel("Energy Visualization", "Show how energy transfers across trophic levels.", new Color(0, 188, 212)));
        goalsCard.addItem(new InfoItemPanel("Population Dynamics", "Observe predator-prey balance and carrying capacity changes.", new Color(0, 188, 212)));

        InfoCardPanel oopCard = new InfoCardPanel("OBJECT-ORIENTED PROGRAMMING", new Color(255, 152, 0));
        oopCard.addItem(new InfoItemPanel("Inheritance", "Shared organism behaviors are inherited from base classes.", new Color(255, 152, 0)));
        oopCard.addItem(new InfoItemPanel("Polymorphism", "Different organism types perform unique actions during simulation.", new Color(255, 152, 0)));
        oopCard.addItem(new InfoItemPanel("Encapsulation", "Organism state and energy values are safely controlled.", new Color(255, 152, 0)));
        oopCard.addItem(new InfoItemPanel("Composition", "Complex GUI systems are constructed using reusable components.", new Color(255, 152, 0)));

        container.add(goalsCard);
        container.add(Box.createVerticalStrut(20));
        container.add(oopCard);
    }
}