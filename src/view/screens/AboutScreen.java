package view.screens;

import app.MainApp;

import view.panels.contentpanels.BackstoryPanel;
import view.panels.contentpanels.PurposePanel;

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