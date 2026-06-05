package main.java.model.organism;

import main.java.model.grid.IGridRead;

public interface IDependent {

    void setParent(Animal parent);
    void followParent(IGridRead grid);
    boolean shouldFollowParent();
}
