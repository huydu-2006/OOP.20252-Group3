package main.java.model.organism;

public interface IMovable extends ISetGrid{
    void move();
    void move(Organism target);
}