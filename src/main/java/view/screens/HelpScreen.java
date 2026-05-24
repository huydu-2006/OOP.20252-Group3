package main.java.view.screens;

import main.java.view.MainApp;
import main.java.view.panels.contentpanels.GameGuidePanel;
import main.java.view.panels.contentpanels.SetupGuidePanel;

import java.util.Arrays;
import java.util.List;

public class HelpScreen extends TabbedScreen {

    public HelpScreen(MainApp parent) {
        super(parent);
    }

    @Override
    protected List<TabEntry> getTabEntries() {
        return Arrays.asList(
                new TabEntry("Game Guide",   new GameGuidePanel()),
                new TabEntry("Setup Guide",  new SetupGuidePanel())
        );
    }
}