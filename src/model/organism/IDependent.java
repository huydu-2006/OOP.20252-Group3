package model.organism;

import model.grid.IGridRead;

public interface IDependent {
    void setParent(Animal parent);
    boolean shouldFollowParent();
    void followParent(IGridRead grid);
}
