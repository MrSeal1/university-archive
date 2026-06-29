package ocp;

public class Hungary implements GrossPriceCalculator{

    @Override
    public double calculate(NewProduct product) {
        return product.netPrice * 1.27;
    }
}
