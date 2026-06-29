package main.model;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;

public class StarSystem {

    String name;

    List<Planet> planets = new ArrayList<Planet>();

    public StarSystem(String name) {
        this.name = name;
    }
    
    public List<Planet> getPlanets() {
        return planets;
    }

    public void addPlanet(Planet planet) {
        planets.add(planet);
    }

    public void removePlanet(Planet planet) {
        if(planets.contains(planet)) {
            planets.remove(planet);
        }
    }

    public Planet getLargestPlanet() {
        Planet largest = planets.stream().max(Comparator.comparing(CelestialBody::getRadius)).orElseThrow(NoSuchElementException::new);
        return largest;
    }

    public Planet getSmallestPlanet() {
        Planet smallest = planets.stream().min(Comparator.comparing(CelestialBody::getRadius)).orElseThrow(NoSuchElementException::new);
        return smallest;
    }
}
