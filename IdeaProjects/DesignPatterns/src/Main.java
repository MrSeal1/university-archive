import decorator.ChineseFood;
import decorator.Food;
import decorator.SeaFood;
import decorator.VegetarianFood;
import factory.Shape;
import factory.ShapeFactory;
import prototype.Beholder;
import prototype.MonsterManager;
import prototype.Ogre;

public class Main {
    public static void main(String[] args) {

        // Prototype
        MonsterManager monsterManager = new MonsterManager();

        Beholder monster1 = monsterManager.createBeholder();
        monster1.numberOfEyes = 8;
        Beholder monster2 = monsterManager.createBeholder();
        monster2.numberOfEyes = 4;

        Ogre monster3 = monsterManager.createOgre();
        monster3.weapons = "Dagger";

        System.out.println(monster1);
        System.out.println(monster2);
        System.out.println(monster3);



        // Decorator
        VegetarianFood vegetarianFood = new VegetarianFood();
        System.out.println(vegetarianFood.prepareFood());
        System.out.println(vegetarianFood.foodPrice());

        Food food1 = new SeaFood(vegetarianFood);
        System.out.println(food1.prepareFood());
        System.out.println(food1.foodPrice());

        Food food2 = new ChineseFood(food1);
        System.out.println(food2.prepareFood());
        System.out.println(food2.foodPrice());



        // Factory
        ShapeFactory factory = new ShapeFactory();
        Shape shape = factory.getShape("CIRCLE");
        Shape shape2 = factory.getShape("SQUARE");

        shape.draw();
        shape2.draw();
    }
}