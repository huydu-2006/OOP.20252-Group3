package main.java.view.panels.simulationpanels;

import javax.swing.*;
import java.awt.*;

public class ControlPanel extends JPanel {

    private JButton startBtn;
    private JButton pauseBtn;
    private JButton stepBtn;
    private JButton undoBtn;
    private JButton redoBtn;
    private JButton resetBtn;
    private JButton backBtn;

    private Runnable onStart;
    private Runnable onPause;
    private Runnable onStep;
    private Runnable onUndo;
    private Runnable onRedo;
    private Runnable onReset;
    private Runnable onBack;

    public ControlPanel() {
        initComponents();
        initLayout();
        initActions();
    }

    private void initComponents() {
        startBtn = new JButton("Start");
        pauseBtn = new JButton("Pause");
        stepBtn = new JButton("Step");
        undoBtn = new JButton("Undo");
        redoBtn = new JButton("Redo");
        resetBtn = new JButton("Reset");
        backBtn = new JButton("Back");

        Font buttonFont = new Font("Arial", Font.BOLD, 16);

        startBtn.setFont(buttonFont);
        pauseBtn.setFont(buttonFont);
        stepBtn.setFont(buttonFont);
        undoBtn.setFont(buttonFont);
        redoBtn.setFont(buttonFont);
        resetBtn.setFont(buttonFont);
        backBtn.setFont(buttonFont);
    }

    private void initLayout() {
        setBorder(BorderFactory.createTitledBorder("Controls"));
        setLayout(new GridLayout(7, 1, 10, 10));

        add(startBtn);
        add(pauseBtn);
        add(stepBtn);
        add(undoBtn);
        add(redoBtn);
        add(resetBtn);
        add(backBtn);
    }

    private void initActions() {
        startBtn.addActionListener(e -> {
            if (onStart != null) {
                onStart.run();
            }
        });

        pauseBtn.addActionListener(e -> {
            if (onPause != null) {
                onPause.run();
            }
        });

        stepBtn.addActionListener(e -> {
            if (onStep != null) {
                onStep.run();
            }
        });

        undoBtn.addActionListener(e -> {
            if (onUndo != null) {
                onUndo.run();
            }
        });

        redoBtn.addActionListener(e -> {
            if (onRedo != null) {
                onRedo.run();
            }
        });

        resetBtn.addActionListener(e -> {
            if (onReset != null) {
                onReset.run();
            }
        });

        backBtn.addActionListener(e -> {
            if (onBack != null) {
                onBack.run();
            }
        });
    }

    public void setOnStart(Runnable onStart) {
        this.onStart = onStart;
    }

    public void setOnPause(Runnable onPause) {
        this.onPause = onPause;
    }

    public void setOnStep(Runnable onStep) {
        this.onStep = onStep;
    }

    public void setOnUndo(Runnable onUndo) {
        this.onUndo = onUndo;
    }

    public void setOnRedo(Runnable onRedo) {
        this.onRedo = onRedo;
    }

    public void setOnReset(Runnable onReset) {
        this.onReset = onReset;
    }

    public void setOnBack(Runnable onBack) {
        this.onBack = onBack;
    }

    public void setSimulationRunning(boolean running) {
        startBtn.setEnabled(!running);
        pauseBtn.setEnabled(running);
        stepBtn.setEnabled(!running);
        undoBtn.setEnabled(!running);
        redoBtn.setEnabled(!running);
    }

    public void setInitialState() {
        startBtn.setEnabled(true);
        pauseBtn.setEnabled(false);
        stepBtn.setEnabled(false);
        undoBtn.setEnabled(false);
        redoBtn.setEnabled(false);
        resetBtn.setEnabled(true);
        backBtn.setEnabled(true);
    }
}