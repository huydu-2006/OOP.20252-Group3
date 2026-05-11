package view;

import view.screens.MainMenuScreen;

import javax.swing.*;
import java.awt.*;

public class MainApp extends JFrame {

    private JPanel currentScreen;

    public MainApp() {
        setTitle("Ecosystem Food Chain Simulator");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        switchScreen(new MainMenuScreen(this));

        setVisible(true);
    }

    public void switchScreen(JPanel screen) {
        if (currentScreen != null) {
            remove(currentScreen);
        }

        currentScreen = screen;
        add(currentScreen, BorderLayout.CENTER);

        revalidate();
        repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainApp::new);
    }
}