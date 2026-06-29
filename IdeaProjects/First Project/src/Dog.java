public class Dog extends Animal implements Attraction {

    public Dog(String name) {
        this.name = name;
    }

    void bark() {
        System.out.println(this.name + " says woof woof!");
    }

    @Override
    public void jump() {
        System.out.println(this.name + " jumps.");
    }
}
