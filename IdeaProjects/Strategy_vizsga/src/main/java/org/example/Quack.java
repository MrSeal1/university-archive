package org.example;

public class Quack implements QuackBehavior {

    @Override
    public void quack() {
        Logger.getInstance().log("Quack!");
    }
}
