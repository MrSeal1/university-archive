package org.example;

public class Gyilkosrobot {
    public int orultseg = 0;
    public boolean milliardosKozelben = false;

    public void frissit() {
        if(orultseg > 10)
            orultseg = orultseg - 10;
        else
            orultseg = 0;
    }

    public void hulyeFeladat() {
        if(orultseg <= 80)
            orultseg = orultseg + 20;

        else if(orultseg > 80 && orultseg < 100)
            orultseg = (100 - orultseg) + orultseg;

    }

    public void milliardos() {
        milliardosKozelben = ! milliardosKozelben;
    }

    public boolean gyilkole() {
        if(orultseg >= 50 || milliardosKozelben)
            return true;
        return false;
    }
}
