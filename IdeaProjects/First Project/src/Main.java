import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Circle circle = new Circle(20);

        System.out.println(circle.radius);

        Dog dog = new Dog("Pluto");
        Cat cat = new Cat();

        List<Attraction> animalList = new ArrayList<>();
        animalList.add(dog);
        animalList.add(cat);
    }
}