package view.screens;

import app.MainApp;

import view.panels.contentpanels.GameGuidePanel;
import view.panels.contentpanels.SetupGuidePanel;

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