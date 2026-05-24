package main.java.view.simulation;

import java.awt.*;

public abstract class OrganismRenderer {

    public abstract void render(Graphics2D g2d, int width, int height);

    protected void enableAntialiasing(Graphics2D g2d) {
        g2d.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );
    }

    protected void drawCenteredCircle(Graphics2D g2d, Color color, int width, int height, double scale) {
        int size = (int) (Math.min(width, height) * scale);
        int x = (width - size) / 2;
        int y = (height - size) / 2;

        g2d.setColor(color);
        g2d.fillOval(x, y, size, size);

        g2d.setColor(new Color(40, 40, 40));
        g2d.drawOval(x, y, size, size);
    }
}