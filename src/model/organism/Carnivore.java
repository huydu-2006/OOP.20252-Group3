package model.organism;

public class Carnivore extends Animal {
    public Carnivore(int x, int y, double energy, int speed, int viewRange, double energyThreshold) {
        super(x, y, energy, speed, viewRange, energyThreshold);
        this.speed = speed;
        this.viewRange = viewRange;
        this.energyThreshold = energyThreshold;
    }

    @Override
    public void update() {
        // Check if dead
        if(!isAlive()) return;
        
        // Base metabolism and aging
        this.age++;
        this.energy -= 1.0; 

        // Scan the environment
        Herbivore targetPrey = findNearestTarget(grid);

        // Action logic
        if(targetPrey != null) {
            // Distance check
            if(this.x == targetPrey.getX() && this.y == targetPrey.getY()) {
                eat(grid, targetPrey);
            } else {
                move(grid, targetPrey); // Hunt the prey
            }
        } else {
            move(grid); // Continue to wander
        }
    }

    @Override
    protected Organism findNearestTarget(Grid grid) {
        if(grid == null) return null;

        Organism nearestPrey = null;
        double minDistance = Double.MAX_VALUE;

        for(Organism org : grid.getOrganisms()) {
            if(org instanceof Herbivore && org.isAlive()) {
                
                // Distance
                double dx = this.x - org.getX();
                double dy = this.y - org.getY();
                double distance = Math.sqrt((dx * dx) + (dy * dy));

                // If the carnival found prey within viewrange and closer to the previous prey -> update
                if(distance <= this.viewRange && distance < minDistance) {
                    minDistance = distance;
                    nearestPrey = (Herbivore) org; // Cast to Herbivore
                }
            }
        }
        return nearestPrey;
    }

    @Override
    public void eat(Grid grid, Organism target) {
        if(target instanceof Herbivore) {
            super.eat(grid, target);
        }
    }

    @Override
    public Organism reproduce() {
        if(this.energy > energyThreshold) {
            this.energy -= 30.0; // Cost for reproduction
            
            return new Carnivore(this.x + 1, this.y, this.energy, this.speed, this.viewRange, this.energyThreshold);
        }
        return null;
    }
}
