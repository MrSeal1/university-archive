package Proxy;

public class Proxy implements ExpensiveObject{

    private static ExpensiveObject expensiveObject;

    @Override
    public void process() {
        if(expensiveObject == null) {
            expensiveObject = new ExpensiveObjectImpl();
        }

        expensiveObject.process();
    }
}
