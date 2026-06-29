public class Main {
    public static void main(String[] args) {

        Duck duck = new WildDuck();
        duck.performFly();
        duck.performQuack();

        duck.flyBehavior = new FlyNoWay();
        duck.quackBehavior = new Tweet();

        duck.performQuack();
        duck.performFly();
    }
}