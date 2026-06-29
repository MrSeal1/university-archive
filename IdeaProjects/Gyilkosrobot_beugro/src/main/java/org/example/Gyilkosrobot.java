package org.example;

public class Gyilkosrobot {
    public int orultseg = 0;
    public boolean milliardosKozelben = false;

    public void robotFrissites() {
        if(orultseg <= 10) {
            orultseg = orultseg - 10;
        }
    }

    public void milliardos() {
        milliardosKozelben = !milliardosKozelben;
    }

    public void hulyeFeladat() {
        if (orultseg >= 100) {

        }
        else if (orultseg <= 80) {
            orultseg = orultseg + 20;
        }
    }

    public boolean gyilkole() {
        if (orultseg >= 50 || milliardosKozelben)
            return true;
        return false;
    }

}
