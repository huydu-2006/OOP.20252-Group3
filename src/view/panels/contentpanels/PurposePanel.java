package view.panels.contentpanels;

import javax.swing.*;
import java.awt.*;

public class PurposePanel extends ScrollableContentPanel {

    @Override
    protected void buildContent(JPanel container) {
        InfoCardPanel goalsCard = new InfoCardPanel("PROJECT GOALS", new Color(0, 188, 212));
        goalsCard.addItem(new InfoItemPanel("Ecosystem Simulation", "Model a small food-chain ecosystem where plants, herbivores, and carnivores interact on a grid.", new Color(0, 188, 212)));
        goalsCard.addItem(new InfoItemPanel("Population Dynamics", "Observe how movement, eating, reproduction, death, and plant spawning affect species balance over time.", new Color(0, 188, 212)));
        goalsCard.addItem(new InfoItemPanel("Interactive Experiment", "Let users configure preset or custom scenarios, step through ticks, adjust runtime speed, and inspect population and energy charts.", new Color(0, 188, 212)));

        InfoCardPanel oopCard = new InfoCardPanel("OBJECT-ORIENTED PROGRAMMING", new Color(255, 152, 0));
        oopCard.addItem(new InfoItemPanel("Inheritance", "Plant, Herbivore, and Carnivore reuse shared state such as position, energy, age, and alive status from Organism.", new Color(255, 152, 0)));
        oopCard.addItem(new InfoItemPanel("Abstraction", "Animal defines common behavior for movable, edible, sensing, eating, dependent, and reproducible organisms while each species supplies its own rules.", new Color(255, 152, 0)));
        oopCard.addItem(new InfoItemPanel("Polymorphism", "SimulationEngine works with organisms through the Organism type, while Plant, Herbivore, and Carnivore provide their own update behavior.", new Color(255, 152, 0)));
        oopCard.addItem(new InfoItemPanel("Encapsulation", "Grid, SimulationConfig, trackers, and organisms keep their internal state controlled through methods instead of direct external modification.", new Color(255, 152, 0)));
        oopCard.addItem(new InfoItemPanel("Interfaces", "IMovable, IEater, IReproducible, IDependent, ISensor, IEdible, IGridRead, SimulationObserver, Validatable, Configurable, Navigable, and Styleable separate behavior contracts from implementations.", new Color(255, 152, 0)));
        oopCard.addItem(new InfoItemPanel("MVC Structure", "The model handles ecosystem rules, the controller connects simulation actions, and the Swing view renders screens, panels, charts, and grid cells.", new Color(255, 152, 0)));
        oopCard.addItem(new InfoItemPanel("Memento Pattern", "SimulationHistory and Caretaker store ecosystem snapshots so the simulation can undo and redo previous states.", new Color(255, 152, 0)));
        oopCard.addItem(new InfoItemPanel("Factory Usage", "OrganismFactory centralizes organism creation so the engine does not need to duplicate spawning details for every organism type.", new Color(255, 152, 0)));
        oopCard.addItem(new InfoItemPanel("Observer Usage", "StatsPanel and EnergyPanel implement SimulationObserver so the controller can push updated population and energy data to the view.", new Color(255, 152, 0)));

        container.add(goalsCard);
        container.add(Box.createVerticalStrut(20));
        container.add(oopCard);
    }
}