package view.screens;

import view.MainApp;
import view.panels.contentpanels.GameGuidePanel;
import view.panels.contentpanels.SetupGuidePanel;

import javax.swing.*;
import java.awt.*;

public class HelpScreen extends JPanel {

    private MainApp parent;

    public HelpScreen(MainApp parent) {

        this.parent = parent;

        setLayout(new BorderLayout());

        JTabbedPane tabs = new JTabbedPane();

        tabs.addTab("Game Guide", new GameGuidePanel());
        tabs.addTab("Setup Guide", new SetupGuidePanel());

        JButton backBtn = new JButton("Back");

        backBtn.addActionListener(e ->
                parent.switchScreen(new MainMenuScreen(parent)));

        add(tabs, BorderLayout.CENTER);
        add(backBtn, BorderLayout.SOUTH);
    }
}