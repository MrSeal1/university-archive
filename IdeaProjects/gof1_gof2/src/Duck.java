public class Duck {
    String name;

    public FlyBehavior flyBehavior;
    public QuackBehavior quackBehavior;

    void swim() {
        System.out.println("Duck swims");
    }

    void performQuack() {
        this.quackBehavior.quack();
    }

    void performFly() {
        this.flyBehavior.fly();
    }
}
