package view.screens;

import view.MainApp;
import view.components.MenuButton;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MainMenuScreen extends JPanel {

    private final MainApp parent;

    public MainMenuScreen(MainApp parent) {

        this.parent = parent;

        initUI();
    }

    private void initUI() {

        setLayout(new BorderLayout());

        setBackground(new Color(24, 28, 34));

        JPanel mainContainer = new JPanel(
                new GridLayout(1, 2, 40, 0)
        );

        mainContainer.setBackground(new Color(24, 28, 34));

        mainContainer.setBorder(
                new EmptyBorder(40, 40, 40, 40)
        );

        /*
         * LEFT PANEL
         */

        JPanel leftPanel = new JPanel();

        leftPanel.setLayout(
                new BoxLayout(leftPanel, BoxLayout.Y_AXIS)
        );

        leftPanel.setBackground(new Color(24, 28, 34));

        leftPanel.setBorder(
                new EmptyBorder(60, 30, 60, 30)
        );

        JLabel title = new JLabel(
                "<html>ECOSYSTEM<br>" +
                "FOOD CHAIN<br>" +
                "SIMULATOR</html>"
        );

        title.setFont(new Font("Arial", Font.BOLD, 46));

        title.setForeground(Color.WHITE);

        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        title.setBorder(
                new EmptyBorder(0, 0, 25, 0)
        );

        JLabel subtitle = new JLabel(
                "<html>" +
                        "Simulate predator-prey interactions,<br>" +
                        "population dynamics, and energy transfer<br>" +
                        "inside a living ecosystem." +
                        "</html>"
        );

        subtitle.setFont(new Font("Arial", Font.PLAIN, 19));

        subtitle.setForeground(new Color(190, 190, 190));

        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        leftPanel.add(Box.createVerticalGlue());

        leftPanel.add(title);

        leftPanel.add(subtitle);

        leftPanel.add(Box.createVerticalGlue());

        /*
         * RIGHT PANEL
         */

        JPanel rightPanel = new JPanel();

        rightPanel.setLayout(
                new BoxLayout(rightPanel, BoxLayout.Y_AXIS)
        );

        rightPanel.setBackground(new Color(24, 28, 34));

        rightPanel.setBorder(
                new EmptyBorder(80, 50, 80, 50)
        );

        MenuButton startBtn =
                new MenuButton(
                        "START SIMULATION",
                        new Color(76, 175, 80)
                );

        MenuButton helpBtn =
                new MenuButton(
                        "HELP & GUIDE",
                        new Color(33, 150, 243)
                );

        MenuButton aboutBtn =
                new MenuButton(
                        "ABOUT PROJECT",
                        new Color(255, 152, 0)
                );

        MenuButton quitBtn =
                new MenuButton(
                        "EXIT APPLICATION",
                        new Color(244, 67, 54)
                );

        startBtn.addActionListener(e ->
                parent.switchScreen(new ConfigScreen(parent)));

        helpBtn.addActionListener(e ->
                parent.switchScreen(new HelpScreen(parent)));

        aboutBtn.addActionListener(e ->
                parent.switchScreen(new AboutScreen(parent)));

        quitBtn.addActionListener(e -> {

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Exit application?",
                    "Confirm Exit",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {

                System.exit(0);
            }
        });

        rightPanel.add(Box.createVerticalGlue());

        rightPanel.add(startBtn);

        rightPanel.add(Box.createVerticalStrut(20));

        rightPanel.add(helpBtn);

        rightPanel.add(Box.createVerticalStrut(20));

        rightPanel.add(aboutBtn);

        rightPanel.add(Box.createVerticalStrut(20));

        rightPanel.add(quitBtn);

        rightPanel.add(Box.createVerticalGlue());

        /*
         * ADD PANELS
         */

        mainContainer.add(leftPanel);

        mainContainer.add(rightPanel);

        add(mainContainer, BorderLayout.CENTER);
    }
}