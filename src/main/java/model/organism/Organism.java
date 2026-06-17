package main.java.model.organism;

import main.java.model.engine.SimulationConfig;

public abstract class Organism {
    private static int counter = 0;

    protected String id;
    protected int x;
    protected int y;
    protected double energy;
    protected int age;
    protected double maxEnergy;
    protected SimulationConfig config;
    protected boolean isDie = false;

    public Organism(int x, int y, double energy, SimulationConfig config){
        counter++;
        this.id = this.getClass().getSimpleName() + "_" + counter;
        this.x=x;
        this.y=y;
        this.energy=energy;
        this.age=0;
        this.config=config;
    }
    
    public abstract void update();
    
    public void die() {
        this.isDie = true;
        this.energy = 0;
        Organism.counter--;
    }

    public double getEnergy(){
        return this.energy;
    }

    public double getMaxEnergy(){
        return this.maxEnergy;
    }

    public void setEnergy(double energy){
        this.energy = energy;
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

    public String getId(){
        return this.id;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getAge() {
        return this.age;
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public static int getCounter() {
        return counter;
    }

    public static void setCounter(int value) {
        counter = value;
    }
}
