package view.screens;

import view.MainApp;
import view.interfaces.Navigable;
import javax.swing.JPanel;

/**
 * Abstract base for all screens.
 * Defines the template structure: initComponents → initLayout → initActions.
 * Implements Navigable so every screen can navigate back.
 */
public abstract class BaseScreen extends JPanel implements Navigable {

    protected final MainApp parent;

    public BaseScreen(MainApp parent) {
        this.parent = parent;
    }

    protected abstract void initComponents();
    protected abstract void initLayout();
    protected void initActions() {}

    @Override
    public void navigateBack() {
        parent.switchScreen(new MainMenuScreen(parent));
    }
}