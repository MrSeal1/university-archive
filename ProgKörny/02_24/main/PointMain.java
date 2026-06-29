package main;

import utils.*;

public class PointMain {
    public static void main(String[] args) {
        Point p = new Point();
        p.setX(3);
        p.setY(3);

        Point cp = new Point();
        cp.setX(1);
        cp.setY(1);

        System.out.println(p.getX() + " " + p.getY());

        p.mirror(cp.getX(), cp.getY());
        System.out.println(p.getX() + " " + p.getY());
    } 
}
