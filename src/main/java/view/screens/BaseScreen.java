package main.java.view.screens;

import main.java.view.MainApp;
import main.java.view.interfaces.Navigable;
import javax.swing.JPanel;

/**
 * Abstract base for all screens.
 * Defines the template structure: initComponents → initLayout → initActions.
 * Implements Navigable so every screen can navigate back.
 */
public abstract class BaseScreen extends JPanel implements Navigable {

    protected final MainApp parent;

    public BaseScreen(MainApp parent) {
        this.parent = parent; // Store the parent MainApp instance for screen switching
    }

    protected abstract void initComponents(); // subclasses must implement to create their UI components
    protected abstract void initLayout(); // subclasses must implement to arrange their components
    protected void initActions() {} // optional for subclasses to override if they have actions

    @Override
    public void navigateBack() {
        parent.switchScreen(new MainMenuScreen(parent)); // default back action goes to MainMenuScreen, can be overridden by subclasses for different behavior
    }
}