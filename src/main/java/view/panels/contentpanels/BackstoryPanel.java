package main.java.view.panels.contentpanels;

import javax.swing.*;
import java.awt.*;

public class BackstoryPanel extends ScrollableContentPanel {

    @Override
    protected void buildContent(JPanel container) {
        InfoCardPanel ecosystemCard = new InfoCardPanel("THE ECOSYSTEM", new Color(76, 175, 80));
        ecosystemCard.addItem(new InfoItemPanel("Fragile Balance", "Species survival depends on maintaining equilibrium within the food chain.", new Color(76, 175, 80)));
        ecosystemCard.addItem(new InfoItemPanel("Resource Competition", "Organisms compete for food, space, and energy.", new Color(76, 175, 80)));

        InfoCardPanel producerCard = new InfoCardPanel("THE PRODUCERS", new Color(139, 195, 74));
        producerCard.addItem(new InfoItemPanel("Energy Foundation", "Plants convert sunlight into usable biological energy.", new Color(139, 195, 74)));
        producerCard.addItem(new InfoItemPanel("Population Growth", "Producer regeneration supports ecosystem stability.", new Color(139, 195, 74)));

        InfoCardPanel predatorCard = new InfoCardPanel("THE CONSUMERS", new Color(244, 67, 54));
        predatorCard.addItem(new InfoItemPanel("Herbivores", "Primary consumers search continuously for plant resources.", new Color(255, 193, 7)));
        predatorCard.addItem(new InfoItemPanel("Carnivores", "Predators regulate herbivore populations through hunting.", new Color(244, 67, 54)));

        container.add(ecosystemCard);
        container.add(Box.createVerticalStrut(20));
        container.add(producerCard);
        container.add(Box.createVerticalStrut(20));
        container.add(predatorCard);
    }
}