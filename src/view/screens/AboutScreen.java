package view.screens;

import view.MainApp;
import view.panels.contentpanels.BackstoryPanel;
import view.panels.contentpanels.PurposePanel;

import javax.swing.*;
import java.awt.*;

public class AboutScreen extends JPanel {

    private MainApp parent;

    public AboutScreen(MainApp parent) {

        this.parent = parent;

        setLayout(new BorderLayout());

        JTabbedPane tabs = new JTabbedPane();

        tabs.addTab("Purpose", new PurposePanel());
        tabs.addTab("Backstory", new BackstoryPanel());

        JButton backBtn = new JButton("Back");

        backBtn.addActionListener(e ->
                parent.switchScreen(new MainMenuScreen(parent)));

        add(tabs, BorderLayout.CENTER);
        add(backBtn, BorderLayout.SOUTH);
    }
}