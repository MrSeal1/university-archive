
package test.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import main.model.Planet;
import main.model.PlanetType;

public class PlanetTest {

    @Test
    void equalsTest() {
        Planet planet1 = new Planet("Earth", 5.972e24, 6371000, PlanetType.TERRESTRIAL);
        Planet planet2 = new Planet("Earth", 5.972e24, 6371000, PlanetType.TERRESTRIAL);
        Planet planet3 = new Planet("Earth", 5.972e24, 6371000, PlanetType.TERRESTRIAL);
        assertEquals(planet1, planet1);

        assertEquals(planet1, planet2);
        assertEquals(planet2, planet1);
        
        assertEquals(planet1, planet2);
        assertEquals(planet2, planet3);
        assertEquals(planet1, planet3);
    }

    @Test
    void hashCodeTest() {
        Planet planet1 = new Planet("Earth", 5.972e24, 6371000, PlanetType.TERRESTRIAL);
        Planet planet2 = new Planet("Earth", 5.972e24, 6371000, PlanetType.TERRESTRIAL);
        assertEquals(planet1.hashCode(), planet2.hashCode());
    }
    
    @Test
    void isLargerThanTest() {
        Planet earth = new Planet("Earth", 5.972e24, 6371000, PlanetType.TERRESTRIAL);
        Planet mars = new Planet("Mars", 6.417e23, 3389000, PlanetType.TERRESTRIAL);
        
        assertTrue(earth.isLargerThan(mars));
        assertFalse(mars.isLargerThan(earth));
    }


    @Test
    void calculateGravityTest() {
        Planet earth = new Planet("Earth", 5.972e24, 6371000, PlanetType.TERRESTRIAL);
        double gravity = earth.calculateGravity();
        assertEquals(9.8, gravity, 0.1);
    }



}
