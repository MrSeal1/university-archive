package main.main;

import main.model.*;

public class Main {
    public static void main(String[] args) {
        StarSystem solarSystem = new StarSystem("Solar System");

        Planet earth = new Planet("Earth", 5.972e24, 6371000, PlanetType.TERRESTRIAL);
        Planet mars = new Planet("Mars", 6.417e23, 3389000, PlanetType.TERRESTRIAL);
        Planet jupiter = new Planet("Jupiter", 1.898e27, 69911000, PlanetType.GAS_GIANT);

        solarSystem.addPlanet(earth);
        solarSystem.addPlanet(mars);
        solarSystem.addPlanet(jupiter);

        System.out.println("Solar System bolygói:");
        for (Planet p : solarSystem.getPlanets()) {
            System.out.println(p.getDescription());
            System.out.println("Gravitáció: " + p.calculateGravity() + " m/s2");
            System.out.println();
        }

        System.out.println("Legnagyobb bolygó: " + solarSystem.getLargestPlanet().getName());
        System.out.println("Legkisebb bolygó: " + solarSystem.getSmallestPlanet().getName());

        System.out.println("Föld nagyobb mint Mars? " + (earth.isLargerThan(mars) ? "Igen" : "Nem"));
    }
}
