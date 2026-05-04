package model.organism;

public abstract class Organism {
    private static int counter = 0;

    protected String id;
    protected int x;
    protected int y;
    protected double energy;
    protected int age;

    public Organism(int x, int y, double energy){
        counter++;
        this.id = this.getClass().getSimpleName() + "_" +counter;
        this.x=x;
        this.y=y;
        this.energy=energy;
        this.age=0;
    }
    
    public abstract void update();
    
    public void die(){
        this.energy=0;
    }

    public double getEnergy(){
        return this.energy;
    }

    public void setEnergy(double energy){
        this.energy=energy;
    }

    public boolean isAlive(){
        return this.energy>0;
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
}
