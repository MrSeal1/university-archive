package ocp;

public class Product {
    private String name;
    private double netPrice;


    public Product(String name, double netPrice) {
        this.name = name;
        this.netPrice = netPrice;
    }

    public double calculatePrice(String country) {
        if(country == "Hungary") {
            return netPrice * 1.27;
        }
        if(country == "Australia") {
            return netPrice * 1.2;
        }
        return -1;
    }
}
