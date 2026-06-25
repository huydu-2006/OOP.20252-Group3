package main.java.view.simulation;

import main.java.model.grid.IGridRead;
import main.java.model.organism.Carnivore;
import main.java.model.organism.Herbivore;
import main.java.model.organism.Organism;
import main.java.model.organism.Plant;
import main.java.view.config.SimulationConfig;

import javax.swing.*;
import java.awt.*;

public class GridView extends JPanel {

    private final int gridSize;
    private final CellView[][] cells;

    public GridView(SimulationConfig config) {
        this.gridSize = config.getGridSize();
        this.cells = new CellView[gridSize][gridSize];

        setLayout(new GridLayout(gridSize, gridSize));
        setBackground(Color.DARK_GRAY);
        setBorder(BorderFactory.createTitledBorder("Simulation Grid"));

        initCells();
    }

    private void initCells() {
        for (int row = 0; row < gridSize; row++) {
            for (int col = 0; col < gridSize; col++) {
                CellView cell = new CellView();
                cells[row][col] = cell;
                add(cell);
            }
        }
    }

    public void renderGrid(IGridRead grid) {
        clearCells();

        for (Organism organism : grid.getOrganisms()) {
            int row = organism.getX();
            int col = organism.getY();

            if (!isInsideView(row, col) || !organism.isAlive()) {
                continue;
            }

            cells[row][col].setRenderer(createRenderer(organism));
        }

        revalidate();
        repaint();
    }

    private void clearCells() {
        for (int row = 0; row < gridSize; row++) {
            for (int col = 0; col < gridSize; col++) {
                cells[row][col].clear();
            }
        }
    }

    private boolean isInsideView(int row, int col) {
        return row >= 0 && col >= 0 && row < gridSize && col < gridSize;
    }

    private OrganismRenderer createRenderer(Organism organism) {
        if (organism instanceof Plant) {
            return new PlantRenderer();
        }

        if (organism instanceof Herbivore) {
            return new HerbivoreRenderer();
        }

        if (organism instanceof Carnivore) {
            return new CarnivoreRenderer();
        }

        return null;
    }
}