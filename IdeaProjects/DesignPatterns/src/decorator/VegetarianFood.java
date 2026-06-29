package decorator;

public class VegetarianFood implements Food{
    @Override
    public String prepareFood() {
        return "Vegetarian food";
    }

    @Override
    public double foodPrice() {
        return 10.0;
    }
}
