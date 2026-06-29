package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class VasarcsarnokTest {
    private final double ALAP_AR = 200.0;

    @Test
    void test1kgAlma() {
        Vasarcsarnok csarnok = new Vasarcsarnok(ALAP_AR);
        double ar = csarnok.getAlmaAr(1);
        assertEquals(ALAP_AR, ar);
    }

    @Test
    void test5kgAlma() {
        Vasarcsarnok vasarcsarnok = new Vasarcsarnok(ALAP_AR);
        double ar = vasarcsarnok.getAlmaAr(5);
        assertEquals(ALAP_AR * 5 * 0.9, ar);
    }

    @Test
    void test20kgAlma() {
        Vasarcsarnok vasarcsarnok = new Vasarcsarnok(ALAP_AR);
        double ar = vasarcsarnok.getAlmaAr(20);
        assertEquals(ALAP_AR * 20 * 0.8, ar);
    }


}