package main.java.view.panels.contentpanels;

import javax.swing.*;
import java.awt.*;

public class SetupGuidePanel extends ScrollableContentPanel {

    @Override
    protected void buildContent(JPanel container) {
        InfoCardPanel setupCard = new InfoCardPanel("SIMULATION SETUP", new Color(156, 39, 176));
        setupCard.addItem(new InfoItemPanel("Plant Population", "Defines the initial number of producers inside the ecosystem.", new Color(76, 175, 80)));
        setupCard.addItem(new InfoItemPanel("Herbivore Population", "Determines how many herbivores begin searching for food.", new Color(255, 193, 7)));
        setupCard.addItem(new InfoItemPanel("Carnivore Population", "Controls the number of predators introduced into the ecosystem.", new Color(244, 67, 54)));
        setupCard.addItem(new InfoItemPanel("Grid Size", "Defines the total ecosystem area available for movement and interaction.", new Color(33, 150, 243)));
        setupCard.addItem(new InfoItemPanel("Scenario Type",
                "Users can choose between selecting a predefined scenario or creating a custom one. " +
                "If a scenario is selected, the corresponding population and grid size settings will be " +
                "automatically applied, users can't modify them.",
                new Color(156, 39, 176)));

        container.add(setupCard);
    }
}