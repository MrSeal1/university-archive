package org.example;

public class Vasarcsarnok {
    private double almaAr;

    public Vasarcsarnok(double almaAr) {
        this.almaAr = almaAr;
    }

    public void setAlmaAr(double almaAr) {
        this.almaAr = almaAr;
    }

    public double getAlmaAr(double kg) {
        if(kg < 0) {
            throw new IllegalArgumentException("Nem lehet negatív kg almát venni");
        }
        else if(kg == 0) {
            throw new IllegalArgumentException("Nem lehet 0kg almát venni.");
        }
        else if(kg >= 100) {
            throw  new IllegalArgumentException("Nem lehet 100kg vagy több almát venni");
        }
        else if(kg >= 20) {
            return kg * almaAr * 0.8;
        }
        else if(kg >= 5) {
            return kg * almaAr * 0.9;
        }
        else {
            return kg * almaAr;
        }
    }
}
