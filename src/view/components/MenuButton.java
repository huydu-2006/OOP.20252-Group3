package view.components;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MenuButton extends JButton {

    private final Color baseColor;
    private final Color hoverColor;

    public MenuButton(String text, Color color) {

        super(text);

        this.baseColor = color;

        this.hoverColor = color.brighter();

        setFont(new Font("Arial", Font.BOLD, 18));

        setForeground(Color.WHITE);

        setBackground(baseColor);

        setFocusPainted(false);

        setBorderPainted(false);

        setCursor(new Cursor(Cursor.HAND_CURSOR));

        setPreferredSize(new Dimension(260, 55));

        setMaximumSize(new Dimension(260, 55));

        setAlignmentX(Component.CENTER_ALIGNMENT);

        setBorder(new EmptyBorder(10, 20, 10, 20));

        addHoverEffect();
    }

    private void addHoverEffect() {

        addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {

                setBackground(hoverColor);
            }

            @Override
            public void mouseExited(MouseEvent e) {

                setBackground(baseColor);
            }
        });
    }
}