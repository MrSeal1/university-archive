package decorator;

public class ChineseFood extends FoodDecorator{
    public ChineseFood(Food newFood) {
        super(newFood);
    }

    @Override
    public String prepareFood() {
        return super.prepareFood() + " with rice and sweet sour sauce.";
    }

    @Override
    public double foodPrice() {
        return super.foodPrice() + 10.0;
    }
}
