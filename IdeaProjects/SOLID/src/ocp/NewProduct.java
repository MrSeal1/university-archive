package ocp;

public class NewProduct {

    String name;
    double netPrice;

    public NewProduct(String name, double netPrice) {
        this.name = name;
        this.netPrice = netPrice;
    }

    public void calculateGrossPrice(GrossPriceCalculator gpc) {
        System.out.println(gpc.calculate(this));
    }
}
