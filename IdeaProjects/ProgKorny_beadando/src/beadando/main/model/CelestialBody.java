package main.model;

public abstract class CelestialBody {
    String name;
    double weight;
    int radius;

    public CelestialBody(String name, double weight, int radius) {
        this.name = name;
        this.weight = weight;
        this.radius = radius;
    }

    public String getName() {
        return name;
    }

    public double getWeight() {
        return weight;
    }

    public int getRadius() {
        return radius;
    }


}
