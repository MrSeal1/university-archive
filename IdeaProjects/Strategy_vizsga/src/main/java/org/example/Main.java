package org.example;

public class Main {
    public static void main(String[] args) {
        FlyBehavior flyWithWings = new FlyWithWings();
        QuackBehavior quack = new Quack();
        WildDuck wildDuck = new WildDuck(flyWithWings, quack);
        Logger.getInstance().log("Wild Duck:");
        wildDuck.quack();
        wildDuck.fly();

        FlyBehavior flyWithJetpack = new FlyWithJetpack();
        QuackBehavior tweet = new Tweet();
        RubberDuck rubberDuck = new RubberDuck(flyWithJetpack, tweet);
        Logger.getInstance().log("Rubber Duck:");
        rubberDuck.quack();
        rubberDuck.fly();


        Logger l1 = Logger.getInstance();
        Logger l2 = Logger.getInstance();

        if (l1 == l2)
            Logger.getInstance().log("Ugyanaz!");

    }
}