package main.java.view.screens;

import main.java.MainApp;

import javax.swing.*;
import java.awt.*;
import java.util.List;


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

    protected abstract List<TabEntry> getTabEntries();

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
} //encapsulates the common structure of a tabbed screen, allowing subclasses to focus on their specific content by just providing the tab entries.