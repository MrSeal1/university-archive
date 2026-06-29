package TemplateMethod;

public class Coffee extends HotBeverageTemplate{

    @Override
    void prepareIngredients() {
        System.out.println("Add coffee granulate");
    }

    @Override
    void sweeten() {
        System.out.println("Add sweetener");
    }
}
