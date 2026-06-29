package test.model;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import main.model.Planet;
import main.model.PlanetType;
import main.model.StarSystem;

public class StarSystemTest {
    
    @Test
    void addPlanetTest() {
        Planet planet = new Planet("Earth", 5.972e24, 6371000, PlanetType.TERRESTRIAL);
        StarSystem starSystem = new StarSystem("Solar System");
        starSystem.addPlanet(planet);
        
        assertTrue(starSystem.getPlanets().contains(planet));
    }

    @Test
    void removePlanetTest() {
        Planet planet = new Planet("Earth", 5.972e24, 6371000, PlanetType.TERRESTRIAL);
        StarSystem starSystem = new StarSystem("Solar System");

        starSystem.addPlanet(planet);
        starSystem.removePlanet(planet);
        
        assertTrue(!starSystem.getPlanets().contains(planet));
    }


}
