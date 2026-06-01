package main.java.model.organism;

import main.java.model.grid.IGridRead;

public interface IDependent {
    void setParent(Animal parent);
    boolean shouldFollowParent();

    void followParent(IGridRead grid);
}
