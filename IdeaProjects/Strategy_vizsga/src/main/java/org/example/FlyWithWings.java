package org.example;

public class FlyWithWings implements FlyBehavior{

    @Override
    public void fly() {
        Logger.getInstance().log("Flies with wings");
    }
}
