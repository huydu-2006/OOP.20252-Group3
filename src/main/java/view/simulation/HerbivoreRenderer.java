package main.java.view.simulation;

import java.awt.*;

public class HerbivoreRenderer extends OrganismRenderer {

    @Override
    public void render(Graphics2D g2d, int width, int height) {
        enableAntialiasing(g2d);

        drawCenteredCircle(g2d, new Color(33, 150, 243), width, height, 0.58);

        int centerX = width / 2;
        int centerY = height / 2;
        int eyeSize = Math.max(2, width / 14);

        g2d.setColor(Color.WHITE);
        g2d.fillOval(centerX - 8, centerY - 6, eyeSize, eyeSize);
        g2d.fillOval(centerX + 5, centerY - 6, eyeSize, eyeSize);

        g2d.setColor(Color.BLACK);
        g2d.fillOval(centerX - 7, centerY - 5, eyeSize / 2 + 1, eyeSize / 2 + 1);
        g2d.fillOval(centerX + 6, centerY - 5, eyeSize / 2 + 1, eyeSize / 2 + 1);
    }
}