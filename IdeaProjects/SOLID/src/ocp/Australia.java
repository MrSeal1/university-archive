package ocp;

public class Australia implements GrossPriceCalculator{
    @Override
    public double calculate(NewProduct product) {
        return product.netPrice * 1.2;
    }
}
