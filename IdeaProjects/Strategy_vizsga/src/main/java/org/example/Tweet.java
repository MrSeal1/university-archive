package org.example;

public class Tweet implements QuackBehavior {
    @Override
    public void quack() {
        Logger.getInstance().log("Tweet!");
    }
}
