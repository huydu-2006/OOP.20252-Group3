package view.panels.contentpanels;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class GameGuidePanel extends JPanel {

    public GameGuidePanel() {

        setLayout(new BorderLayout());

        setBackground(new Color(24, 28, 34));

        JPanel container = new JPanel();

        container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));

        container.setBackground(new Color(24, 28, 34));

        container.setBorder(new EmptyBorder(20, 20, 20, 20));

        InfoCardPanel energyCard =
                new InfoCardPanel(
                        "ENERGY FLOW",
                        new Color(76, 175, 80)
                );

        energyCard.addItem(new InfoItemPanel(
                "Producers",
                "Plants generate energy through photosynthesis and provide the foundation of the ecosystem.",
                new Color(76, 175, 80)
        ));

        energyCard.addItem(new InfoItemPanel(
                "Herbivores",
                "Herbivores consume plants and transfer energy to higher trophic levels.",
                new Color(255, 193, 7)
        ));

        energyCard.addItem(new InfoItemPanel(
                "Carnivores",
                "Carnivores hunt herbivores and regulate prey populations.",
                new Color(244, 67, 54)
        ));

        InfoCardPanel controlsCard =
                new InfoCardPanel(
                        "SIMULATION CONTROLS",
                        new Color(33, 150, 243)
                );

        controlsCard.addItem(new InfoItemPanel(
                "Start",
                "Begins continuous ecosystem simulation updates.",
                new Color(33, 150, 243)
        ));

        controlsCard.addItem(new InfoItemPanel(
                "Pause",
                "Temporarily freezes all simulation activity.",
                new Color(33, 150, 243)
        ));

        controlsCard.addItem(new InfoItemPanel(
                "Step",
                "Advances the ecosystem one simulation tick at a time.",
                new Color(33, 150, 243)
        ));

        InfoCardPanel survivalCard =
                new InfoCardPanel(
                        "SURVIVAL RULES",
                        new Color(255, 87, 34)
                );

        survivalCard.addItem(new InfoItemPanel(
                "Energy Consumption",
                "All organisms lose energy as time passes.",
                new Color(255, 87, 34)
        ));

        survivalCard.addItem(new InfoItemPanel(
                "Death Conditions",
                "Organisms die when their energy reaches zero.",
                new Color(255, 87, 34)
        ));

        survivalCard.addItem(new InfoItemPanel(
                "Reproduction",
                "Organisms reproduce when enough energy has been accumulated.",
                new Color(255, 87, 34)
        ));

        container.add(energyCard);

        container.add(Box.createVerticalStrut(20));

        container.add(controlsCard);

        container.add(Box.createVerticalStrut(20));

        container.add(survivalCard);

        JScrollPane scrollPane = new JScrollPane(container);

        scrollPane.setBorder(null);

        add(scrollPane, BorderLayout.CENTER);
    }
}