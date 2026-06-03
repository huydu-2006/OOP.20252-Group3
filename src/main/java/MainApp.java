package main.java;

import main.java.view.screens.BaseScreen;
import main.java.view.screens.MainMenuScreen;

import javax.swing.*;
import java.awt.*;

public class MainApp extends JFrame {

    private BaseScreen currentScreen; // Polymorphic reference to the current screen, can hold any subclass of BaseScreen

    public MainApp() {

        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
            } catch (Exception ignored) {}

            setTitle("Ecosystem Food Chain Simulator");
            setSize(1200, 800);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLocationRelativeTo(null); // Center the window on the screen
            setLayout(new BorderLayout()); // Use BorderLayout to easily switch screens in the center

            switchScreen(new MainMenuScreen(this)); // Start with the main menu screen, passing 'this' so screens can call switchScreen()
            setVisible(true);
        });
    }

    // Accepts BaseScreen instead of JPanel — enforces the screen hierarchy
    public void switchScreen(BaseScreen screen) { // polymorphic parameter allows any subclass of BaseScreen to be passed in
        if (currentScreen != null) remove(currentScreen);
        currentScreen = screen;
        add(currentScreen, BorderLayout.CENTER); // add the new screen to the frame(at center)
        revalidate();
        repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainApp::new); // Start the app on the Event Dispatch Thread
    }
}