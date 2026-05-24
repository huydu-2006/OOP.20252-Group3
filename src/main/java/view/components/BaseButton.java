package main.java.view.components;

import main.java.view.interfaces.Styleable;
import javax.swing.JButton;

public abstract class BaseButton extends JButton implements Styleable {

    public BaseButton(String text) {
        super(text);
    }

    @Override
    public abstract void applyStyle();
}