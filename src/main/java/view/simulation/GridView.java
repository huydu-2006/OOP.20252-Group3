package main.java.view.simulation;

import main.java.view.config.SimulationConfig;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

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
        loadInitialOrganisms(config);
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

    private void loadInitialOrganisms(SimulationConfig config) {
        List<Point> positions = createShuffledPositions();

        int index = 0;
        index = placeOrganisms(positions, index, config.getPlantCount(), new PlantRenderer());
        index = placeOrganisms(positions, index, config.getHerbivoreCount(), new HerbivoreRenderer());
        placeOrganisms(positions, index, config.getCarnivoreCount(), new CarnivoreRenderer());
    }

    private List<Point> createShuffledPositions() {
        List<Point> positions = new ArrayList<>();

        for (int row = 0; row < gridSize; row++) {
            for (int col = 0; col < gridSize; col++) {
                positions.add(new Point(row, col));
            }
        }

        Collections.shuffle(positions);
        return positions;
    }

    private int placeOrganisms(
            List<Point> positions,
            int startIndex,
            int count,
            OrganismRenderer renderer
    ) {
        int placed = 0;
        int index = startIndex;

        while (placed < count && index < positions.size()) {
            Point position = positions.get(index);
            cells[position.x][position.y].setRenderer(renderer);

            placed++;
            index++;
        }

        return index;
    }
}