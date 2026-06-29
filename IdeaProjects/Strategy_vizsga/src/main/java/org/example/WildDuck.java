package org.example;

public class WildDuck extends Duck{

    public WildDuck(FlyBehavior flyBehavior, QuackBehavior quackBehavior) {
        super.flyBehavior = flyBehavior;
        super.quackBehavior = quackBehavior;
    }

}
