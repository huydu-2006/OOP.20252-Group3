package main.java.model.organism;

import javax.swing.text.html.parser.Entity;

import main.java.model.engine.SimulationConfig;

public abstract class Organism {
    private int x;
    private int y;
    protected double energy;
    protected int age;
    protected double maxEnergy;
    protected SimulationConfig config;
    private boolean isDie = false;
    private OrganismType organismType;

    public Organism(int x, int y, double energy, SimulationConfig config, OrganismType organismType){
        this.x=x;
        this.y=y;
        this.energy=energy;
        this.age=0;
        this.config=config;
        this.organismType=organismType;
    }

    public EntityState exportState(){
        return new EntityState(organismType, x, y, energy, age);
    }

    public void applyState(EntityState entityState){
        this.organismType=entityState.organismType();
        this.x=entityState.x();
        this.y=entityState.y();
        this.energy=entityState.energy();
        this.age=entityState.age();
    }

    public abstract void update();
    
    public void die() {
        this.isDie = true;
        this.energy = 0;
    }

    public double getEnergy(){
        return this.energy;
    }

    public boolean isAlive(){
        return !this.isDie && this.energy > 0;
    }

    public int getX(){
        return this.x;
    }

    public int getY(){
        return this.y;
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }
}
