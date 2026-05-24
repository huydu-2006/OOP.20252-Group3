package main.java.view.screens;

import main.java.view.MainApp;
import main.java.view.panels.contentpanels.BackstoryPanel;
import main.java.view.panels.contentpanels.PurposePanel;

import java.util.Arrays;
import java.util.List;

public class AboutScreen extends TabbedScreen {

    public AboutScreen(MainApp parent) {
        super(parent);
    }

    @Override
    protected List<TabEntry> getTabEntries() {
        return Arrays.asList(
                new TabEntry("Purpose",   new PurposePanel()),
                new TabEntry("Backstory", new BackstoryPanel())
        );
    }
}