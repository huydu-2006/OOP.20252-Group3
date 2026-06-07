package main.java.model.organism;

import main.java.model.grid.IGridRead;

/**
 * Interface for organisms that can depend on or follow another organism (usually a parent).
 */
public interface IDependent {
    void setParent(Animal parent);
    boolean shouldFollowParent();
    void followParent(IGridRead grid);
}
