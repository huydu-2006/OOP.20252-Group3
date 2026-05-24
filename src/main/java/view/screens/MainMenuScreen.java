package main.java.view.screens;

import main.java.view.MainApp;
import main.java.view.components.MenuButton;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MainMenuScreen extends BaseScreen {

    private MenuButton startBtn;
    private MenuButton helpBtn;
    private MenuButton aboutBtn;
    private MenuButton quitBtn;

    public MainMenuScreen(MainApp parent) {
        super(parent); // Pass parent to BaseScreen constructor
        initComponents();
        initLayout();
        initActions();
    }

    @Override
    protected void initComponents() {
        startBtn = new MenuButton("START SIMULATION", new Color(76, 175, 80));
        helpBtn  = new MenuButton("HELP & GUIDE",     new Color(33, 150, 243));
        aboutBtn = new MenuButton("ABOUT PROJECT",    new Color(255, 152, 0));
        quitBtn  = new MenuButton("EXIT APPLICATION", new Color(244, 67, 54));
    }

    @Override
    protected void initLayout() {
        setLayout(new BorderLayout());
        setBackground(new Color(24, 28, 34));

        JPanel mainContainer = new JPanel(new GridLayout(1, 2, 40, 0));
        mainContainer.setBackground(new Color(24, 28, 34));
        mainContainer.setBorder(new EmptyBorder(40, 40, 40, 40));
        mainContainer.add(buildLeftPanel());
        mainContainer.add(buildRightPanel());

        add(mainContainer, BorderLayout.CENTER);
    }

    private JPanel buildLeftPanel() {
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBackground(new Color(24, 28, 34));
        leftPanel.setBorder(new EmptyBorder(60, 30, 60, 30));

        JLabel title = new JLabel(
                "<html>ECOSYSTEM<br>FOOD CHAIN<br>SIMULATOR</html>"
        );
        title.setFont(new Font("Arial", Font.BOLD, 46));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        title.setBorder(new EmptyBorder(0, 0, 25, 0));

        JLabel subtitle = new JLabel(
                "<html>Simulate predator-prey interactions,<br>" +
                "population dynamics, and energy transfer<br>" +
                "inside a living ecosystem.</html>"
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 25));
        subtitle.setForeground(new Color(190, 190, 190));
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        leftPanel.add(Box.createVerticalGlue());
        leftPanel.add(title);
        leftPanel.add(subtitle);
        leftPanel.add(Box.createVerticalGlue());

        return leftPanel;
    }

    private JPanel buildRightPanel() {
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBackground(new Color(24, 28, 34));
        rightPanel.setBorder(new EmptyBorder(80, 50, 80, 50));

        rightPanel.add(Box.createVerticalGlue());
        rightPanel.add(startBtn);
        rightPanel.add(Box.createVerticalStrut(20));
        rightPanel.add(helpBtn);
        rightPanel.add(Box.createVerticalStrut(20));
        rightPanel.add(aboutBtn);
        rightPanel.add(Box.createVerticalStrut(20));
        rightPanel.add(quitBtn);
        rightPanel.add(Box.createVerticalGlue());

        return rightPanel;
    }

    @Override
    protected void initActions() {
        startBtn.addActionListener(e -> parent.switchScreen(new ConfigScreen(parent)));
        helpBtn .addActionListener(e -> parent.switchScreen(new HelpScreen(parent)));
        aboutBtn.addActionListener(e -> parent.switchScreen(new AboutScreen(parent)));
        quitBtn .addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                    this, "Exit application?", "Confirm Exit", JOptionPane.YES_NO_OPTION
            );
            if (confirm == JOptionPane.YES_OPTION) System.exit(0);
        });
    }
}