package main.java.model.organism;

/**
 * Interface for objects that can be consumed for energy.
 */
public interface IEdible {
    double getEnergyValue();
    void consumed();
}
