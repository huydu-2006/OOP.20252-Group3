package model.organism;

public class Herbivore extends Animal {

    public Herbivore(int x, int y, double energy, int speed, int viewRange, double energyThreshold) {
        super(x, y, energy, speed, viewRange, energyThreshold);
        this.speed = speed;
        this.viewRange = viewRange;
        this.energyThreshold = energyThreshold;
    }

    @Override
    public void update() 
    {
        if(!isAlive()) return;
        this.age++;
        this.energy -= 0.5; 

        Organism targetFood = findNearestTarget(grid);

        if (targetFood != null) 
        {
            if(this.x == targetFood.getX() && this.y == targetFood.getY()) 
            {
                eat(grid, targetFood);
            } else {
                move(grid, targetFood); 
            }
        } else {
            move(grid); 
        }
    }

    @Override
    protected Organism findNearestTarget(Grid grid) 
    {
        if(grid == null) return null;
        Organism nearestPlant = null;
        double minDistance = Double.MAX_VALUE;

        for(Organism org : grid.getOrganisms())
        {
            if (org instanceof Plant && org.isAlive()) 
            {
                double distance = Math.sqrt(Math.pow(this.x - org.getX(), 2) + Math.pow(this.y - org.getY(), 2));
                if (distance <= this.viewRange && distance < minDistance) 
                {
                    minDistance = distance;
                    nearestPlant = (Plant) org; 
                }
            }
        }
        return nearestPlant;
    }

    @Override
    public void eat(Grid grid, Organism target) {
        if(target instanceof Plant) 
        {
            super.eat(grid, target);
        }
    }

    @Override
    public Herbivore reproduce()
    {
        if (this.energy > energyThreshold)
        {
            this.energy -= 30.0; // Cost for reproduction
            return new Herbivore(this.x + 1, this.y, this.energy, this.speed, this.viewRange, this.energyThreshold); 
        }
        return null;
    }
}