package main.java.view.panels.contentpanels;

import javax.swing.*;
import java.awt.*;

public class PurposePanel extends ScrollableContentPanel {

    @Override
    protected void buildContent(JPanel container) {
        InfoCardPanel goalsCard = new InfoCardPanel("PROJECT GOALS", new Color(0, 188, 212));
        goalsCard.addItem(new InfoItemPanel("Ecosystem Simulation", "Model a small food-chain ecosystem where plants, herbivores, and carnivores interact on a grid.", new Color(0, 188, 212)));
        goalsCard.addItem(new InfoItemPanel("Population Dynamics", "Observe how movement, eating, reproduction, death, and plant spawning affect species balance over time.", new Color(0, 188, 212)));
        goalsCard.addItem(new InfoItemPanel("Interactive Experiment", "Let users configure scenarios, step through ticks, adjust runtime settings, and inspect how the ecosystem changes.", new Color(0, 188, 212)));

        InfoCardPanel oopCard = new InfoCardPanel("OBJECT-ORIENTED PROGRAMMING", new Color(255, 152, 0));
        oopCard.addItem(new InfoItemPanel("Inheritance", "Plant, Herbivore, and Carnivore reuse common state such as position, energy, age, and alive status from Organism.", new Color(255, 152, 0)));
        oopCard.addItem(new InfoItemPanel("Abstraction", "Animal defines shared movement, eating, and reproduction contracts while each species supplies its own target and behavior rules.", new Color(255, 152, 0)));
        oopCard.addItem(new InfoItemPanel("Polymorphism", "SimulationEngine updates organisms through the Organism type, allowing each subclass to run its own update behavior.", new Color(255, 152, 0)));
        oopCard.addItem(new InfoItemPanel("Encapsulation", "Grid, Cell, SimulationConfig, and Organism keep internal state controlled through methods instead of direct external modification.", new Color(255, 152, 0)));
        oopCard.addItem(new InfoItemPanel("Interfaces", "IMovable, IEater, IReproducible, ISetGrid, SimulationObserver, Validatable, and Configurable separate behavior contracts from implementations.", new Color(255, 152, 0)));
        oopCard.addItem(new InfoItemPanel("MVC Structure", "The model handles ecosystem rules, the controller connects simulation actions, and the Swing view renders screens, panels, and grid cells.", new Color(255, 152, 0)));
        oopCard.addItem(new InfoItemPanel("Memento Pattern", "SimulationEngine stores ecosystem snapshots through Caretaker so the simulation can undo and redo previous states.", new Color(255, 152, 0)));
        oopCard.addItem(new InfoItemPanel("Factory Usage", "IOrganismFactory lets the engine create organisms without hard-coding every spawning detail into the grid logic.", new Color(255, 152, 0)));

        container.add(goalsCard);
        container.add(Box.createVerticalStrut(20));
        container.add(oopCard);
    }
}