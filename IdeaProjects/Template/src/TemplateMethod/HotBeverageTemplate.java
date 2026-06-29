package TemplateMethod;

public abstract class HotBeverageTemplate {
    // Közös és kötelező
    private void boilWater(){
        System.out.println("Boiling water ...");
    }

    // Nem közös, de kötelező
    abstract void prepareIngredients();
    abstract void sweeten();

    // Opcionális
    protected void addRum(){}

    // Közös és kötelező
    private void server(){
        System.out.println("Serving hot beverage.");
    }

    // Sablonfüggvény
    public void prepareHotBeverage() {
        boilWater();
        prepareIngredients();
        sweeten();
        addRum();
        server();
    }
}
