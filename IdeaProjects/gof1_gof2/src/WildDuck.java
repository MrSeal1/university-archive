public class WildDuck extends Duck{

    WildDuck() {
        // Kompozíció
        this.quackBehavior = new Quack();
        this.flyBehavior = new FlyWithWings();
    }
}
