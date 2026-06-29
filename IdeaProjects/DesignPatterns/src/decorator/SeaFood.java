package decorator;

public class SeaFood extends FoodDecorator {

    public SeaFood(Food newFood) {
        super(newFood);
    }

    @Override
    public String prepareFood() {
        return super.prepareFood() + " with shrimp and lobster";
    }

    @Override
    public double foodPrice() {
        return super.foodPrice() + 20;
    }
}
