package visitor;

public class ConcreteVisitor implements Visitor{
    @Override
    public void visit(Computer computer) {
        System.out.println("This is a computer");
    }

    @Override
    public void visit(Monitor monitor) {
        System.out.println("This is a monitor");
    }
}
