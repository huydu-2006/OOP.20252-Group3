package main.java.view.panels.contentpanels;

import javax.swing.*;
import java.awt.*;

public class BackstoryPanel extends ScrollableContentPanel {

    @Override
    protected void buildContent(JPanel container) {
        InfoCardPanel storyCard = new InfoCardPanel("A SMALL LIVING GRID", new Color(76, 175, 80));
        storyCard.addItem(new InfoItemPanel("The First Morning", "A quiet field wakes up with patches of plants scattered across the land, storing energy and slowly growing stronger.", new Color(76, 175, 80)));
        storyCard.addItem(new InfoItemPanel("The Hungry Wanderers", "Herbivores begin searching for nearby plants. When food is close, they move toward it; when it is not, they wander and spend energy.", new Color(255, 193, 7)));
        storyCard.addItem(new InfoItemPanel("The Hunters Arrive", "Carnivores follow the movement of herbivores, keeping their population in check while fighting against their own energy loss.", new Color(244, 67, 54)));
        storyCard.addItem(new InfoItemPanel("The Balance", "Every tick changes the world a little: some organisms eat, some reproduce, some die, and new plants may appear to keep the chain alive.", new Color(33, 150, 243)));
        storyCard.addItem(new InfoItemPanel("The Experiment", "By changing the configuration, the user can create a stable ecosystem, an overcrowded field, or a collapse where one species disappears.", new Color(156, 39, 176)));

        container.add(storyCard);
    }
}