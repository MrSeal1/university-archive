package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GyilkosrobotTest {

    @Test
    void gyilkoleAlapbol() {
        Gyilkosrobot robot = new Gyilkosrobot();

        assertFalse(robot.gyilkole());
    }

    @Test
    void gyilkoleHaTobbMintOtven() {
        Gyilkosrobot robot = new Gyilkosrobot();

        robot.hulyeFeladat();
        robot.hulyeFeladat();
        robot.hulyeFeladat();

        assertTrue(robot.gyilkole());
    }

    @Test
    void gyilkoleHaMilliardosKozelVan() {
        Gyilkosrobot robot = new Gyilkosrobot();

        robot.milliardos();

        assertTrue(robot.gyilkole());
    }

    @Test
    void gyilkoleHaOtven() {
        Gyilkosrobot robot = new Gyilkosrobot();

        robot.hulyeFeladat();
        robot.hulyeFeladat();
        robot.hulyeFeladat();
        robot.frissit();

        assertTrue(robot.gyilkole());
    }

}