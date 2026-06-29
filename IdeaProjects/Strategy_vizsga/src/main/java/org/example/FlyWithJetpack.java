package org.example;

public class FlyWithJetpack implements FlyBehavior{

    @Override
    public void fly() {
        Logger.getInstance().log("Flies with jetpack");
    }
}
