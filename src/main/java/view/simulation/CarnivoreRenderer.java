package main.java.view.simulation;

import java.awt.*;

public class CarnivoreRenderer extends OrganismRenderer {

    @Override
    public void render(Graphics2D g2d, int width, int height) {
        enableAntialiasing(g2d);

        drawCenteredCircle(g2d, new Color(244, 67, 54), width, height, 0.72);

        int centerX = width / 2;
        int centerY = height / 2;

        Polygon leftEar = new Polygon();
        leftEar.addPoint(centerX - 14, centerY - 10);
        leftEar.addPoint(centerX - 7, centerY - 22);
        leftEar.addPoint(centerX - 2, centerY - 10);

        Polygon rightEar = new Polygon();
        rightEar.addPoint(centerX + 2, centerY - 10);
        rightEar.addPoint(centerX + 7, centerY - 22);
        rightEar.addPoint(centerX + 14, centerY - 10);

        g2d.setColor(new Color(198, 40, 40));
        g2d.fillPolygon(leftEar);
        g2d.fillPolygon(rightEar);

        g2d.setColor(Color.WHITE);
        g2d.fillOval(centerX - 9, centerY - 5, 5, 5);
        g2d.fillOval(centerX + 4, centerY - 5, 5, 5);

        g2d.setColor(Color.BLACK);
        g2d.fillOval(centerX - 8, centerY - 4, 2, 2);
        g2d.fillOval(centerX + 5, centerY - 4, 2, 2);
    }
}