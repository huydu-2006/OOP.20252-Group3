package view.screens;

import view.MainApp;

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
        initActions();
    }

    @Override
    protected final void initComponents() {
        tabs = new JTabbedPane();
        backBtn = new JButton("Back");
        // Polymorphic dispatch: calls the subclass override of getTabEntries()
        for (TabEntry entry : getTabEntries()) {
            tabs.addTab(entry.title(), entry.panel());
        }
    }

    @Override
    protected final void initLayout() {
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

    // Simple value holder — no record syntax needed, works on Java 8+
    protected static class TabEntry {
        private final String title;
        private final JPanel panel;

        public TabEntry(String title, JPanel panel) {
            this.title = title;
            this.panel = panel;
        }

        public String title() { return title; }
        public JPanel panel() { return panel; }
    }
}