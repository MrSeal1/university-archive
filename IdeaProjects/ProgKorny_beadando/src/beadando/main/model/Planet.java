package main.model;

import java.util.Objects;

public class Planet extends CelestialBody implements Describable {

    PlanetType planetType;

    public Planet(String name, double weight, int radius, PlanetType planetType) {
        super(name, weight, radius);
        this.planetType = planetType;
    }

    @Override
    public String getDescription() {
        return this.name + ": " + this.weight + " tonna, " + this.radius + "m átmérő";
    }

    @Override
    public boolean equals(Object obj) {
        if(obj == this) {
            return true;
        }
        if(obj == null || !(obj instanceof Planet)) {
            return false;
        }

        Planet that = (Planet)obj;

        return that.name == this.name && that.weight == this.weight && that.radius == this.radius;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(this);
    }

    public double calculateGravity() {
        double G = 6.67430e-11; 
        return (G * this.weight) / ((double)this.radius * this.radius);
    }

    public boolean isLargerThan(Planet other) {
        return this.radius > other.radius;
    }
    
    
}
