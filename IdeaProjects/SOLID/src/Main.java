import lsp.Admin;
import lsp.User;
import ocp.*;

public class Main {
    public static void main(String[] args) {
        // SRP
        NewText text = new NewText();
        text.setText("Single Responsibility Principle");
        text.appendText(" Hello World");

        TextDisplay display = new TextDisplay(text);
        display.printText();
        display.printTextWordByWord();
        display.printTextUppercase();


        // OCP
        double grossPrice = 0;
        Product product = new Product("Milk", 300);
        grossPrice = product.calculatePrice("Hungary");
        grossPrice = product.calculatePrice("Australia");
        System.out.println(grossPrice);

        NewProduct newProduct = new NewProduct("Bread", 400);
        GrossPriceCalculator hungary = new Hungary();
        GrossPriceCalculator australia = new Australia();
        newProduct.calculateGrossPrice(hungary);
        newProduct.calculateGrossPrice(australia);

        // LSP
        User user = new User("User");
        user.login();

        user = new Admin("Admin");
        user.login();
        
    }
}