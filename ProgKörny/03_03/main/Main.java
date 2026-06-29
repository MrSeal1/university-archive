package main;
import utils.RandomWalk;

public class Main {
    public static void main(String[] args) {
        RandomWalk rnd = new RandomWalk(0, 0);

        for(int i = 0; i < 10000; i++) {
            rnd.Walk();
            System.out.println(rnd);
        }

        rnd.x = 0;
        rnd.y = 0;
        RandomWalk rnd2 = new RandomWalk(325, 1);

        System.out.println(rnd.equals(rnd2));

        System.out.println(rnd.hashCode());
        System.out.println(rnd2.hashCode());
    }
}