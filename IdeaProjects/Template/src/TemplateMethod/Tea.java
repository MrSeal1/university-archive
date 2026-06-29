package TemplateMethod;

public class Tea extends HotBeverageTemplate{
    @Override
    void prepareIngredients() {
        System.out.println("Add tea leaf");
    }

    @Override
    void sweeten() {
        System.out.println("Add sugar");
    }

    @Override
    protected void addRum() {
        System.out.println("Add rum");
    }
}
