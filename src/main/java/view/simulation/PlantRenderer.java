package main.java.view.simulation;

import java.awt.*;

public class PlantRenderer extends OrganismRenderer {

    @Override
    public void render(Graphics2D g2d, int width, int height) {
        enableAntialiasing(g2d);

        int centerX = width / 2;
        int centerY = height / 2;

        g2d.setColor(new Color(76, 175, 80));
        g2d.fillOval(centerX - 6, centerY - 10, 12, 16);

        g2d.setColor(new Color(46, 125, 50));
        g2d.drawLine(centerX, centerY + 6, centerX, centerY + 14);

        g2d.setColor(new Color(102, 187, 106));
        g2d.fillOval(centerX - 12, centerY - 3, 10, 7);
        g2d.fillOval(centerX + 2, centerY - 3, 10, 7);
    }
}