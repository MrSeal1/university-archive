package Proxy;

public class ExpensiveObjectImpl implements ExpensiveObject{

    public ExpensiveObjectImpl() {
        heavyInitialization();
    }

    private void heavyInitialization() {
        System.out.println("Initializing...");
    }

    @Override
    public void process() {
        System.out.println("Processing...");
    }
}
