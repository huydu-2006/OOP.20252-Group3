package main.java.view.simulation;

import javax.swing.*;
import java.awt.*;

public class CellView extends JPanel {

    private OrganismRenderer renderer;

    public CellView() {
        setBackground(new Color(245, 245, 245));
        setBorder(BorderFactory.createLineBorder(new Color(210, 210, 210)));
    }

    public void setRenderer(OrganismRenderer renderer) {
        this.renderer = renderer;
        repaint();
    }

    public void clear() {
        renderer = null;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (renderer == null) {
            return;
        }

        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        renderer.render(g2d, getWidth(), getHeight());
        g2d.dispose();
    }
}