package view.panels.contentpanels;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class BackstoryPanel extends JPanel {

    public BackstoryPanel() {

        setLayout(new BorderLayout());

        setBackground(new Color(24, 28, 34));

        JPanel container = new JPanel();

        container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));

        container.setBackground(new Color(24, 28, 34));

        container.setBorder(new EmptyBorder(20, 20, 20, 20));

        InfoCardPanel ecosystemCard =
                new InfoCardPanel(
                        "THE ECOSYSTEM",
                        new Color(76, 175, 80)
                );

        ecosystemCard.addItem(new InfoItemPanel(
                "Fragile Balance",
                "Species survival depends on maintaining equilibrium within the food chain.",
                new Color(76, 175, 80)
        ));

        ecosystemCard.addItem(new InfoItemPanel(
                "Resource Competition",
                "Organisms compete for food, space, and energy.",
                new Color(76, 175, 80)
        ));

        InfoCardPanel producerCard =
                new InfoCardPanel(
                        "THE PRODUCERS",
                        new Color(139, 195, 74)
                );

        producerCard.addItem(new InfoItemPanel(
                "Energy Foundation",
                "Plants convert sunlight into usable biological energy.",
                new Color(139, 195, 74)
        ));

        producerCard.addItem(new InfoItemPanel(
                "Population Growth",
                "Producer regeneration supports ecosystem stability.",
                new Color(139, 195, 74)
        ));

        InfoCardPanel predatorCard =
                new InfoCardPanel(
                        "THE CONSUMERS",
                        new Color(244, 67, 54)
                );

        predatorCard.addItem(new InfoItemPanel(
                "Herbivores",
                "Primary consumers search continuously for plant resources.",
                new Color(255, 193, 7)
        ));

        predatorCard.addItem(new InfoItemPanel(
                "Carnivores",
                "Predators regulate herbivore populations through hunting.",
                new Color(244, 67, 54)
        ));

        container.add(ecosystemCard);

        container.add(Box.createVerticalStrut(20));

        container.add(producerCard);

        container.add(Box.createVerticalStrut(20));

        container.add(predatorCard);

        JScrollPane scrollPane = new JScrollPane(container);

        scrollPane.setBorder(null);

        add(scrollPane, BorderLayout.CENTER);
    }
}