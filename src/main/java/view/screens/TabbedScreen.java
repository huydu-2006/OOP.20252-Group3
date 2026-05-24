package main.java.view.screens;

import main.java.view.MainApp;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Abstract base for screens that display a JTabbedPane + Back button.
 * Subclasses only need to override getTabEntries() — polymorphism does the rest.
 */
public abstract class TabbedScreen extends BaseScreen {

    protected JTabbedPane tabs;
    protected JButton backBtn;

    public TabbedScreen(MainApp parent) {
        super(parent);
        initComponents();
        initLayout();
        initActions(); //separation of concerns: initComponents creates components, initLayout arranges them, initActions attaches behavior. This keeps each method focused and easier to maintain.
    }

    @Override
    protected final void initComponents() { // encapsulated method to initialize components, with runtime polymorphism for tab entries
        tabs = new JTabbedPane();
        backBtn = new JButton("Back");
        // runtime polymorphism: getTabEntries() will call the subclass's implementation, allowing each screen to define its own tabs
        for (TabEntry entry : getTabEntries()) {
            tabs.addTab(entry.title(), entry.panel());
        }
    }

    @Override
    protected final void initLayout() {//encapsulated method to set up the layout, with a consistent structure for all tabbed screens
        setLayout(new BorderLayout());
        add(tabs, BorderLayout.CENTER);
        add(backBtn, BorderLayout.SOUTH);
    }

    @Override
    protected final void initActions() {
        backBtn.addActionListener(e -> navigateBack());
    }

    /** Subclasses declare their tab titles and panels here. */
    protected abstract List<TabEntry> getTabEntries();

    // Simple value holder 
    protected static class TabEntry { // usage: new TabEntry("Tab Title", new SomePanel()) which is more readable than a 2-arg constructor with no field names
        private final String title;
        private final JPanel panel;

        public TabEntry(String title, JPanel panel) {
            this.title = title;
            this.panel = panel;
        }

        public String title() { return title; }
        public JPanel panel() { return panel; }
    }
} //encapsulates the common structure of a tabbed screen, allowing subclasses to focus on their specific content by just providing the tab entries.