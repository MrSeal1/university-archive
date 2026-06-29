package visitor;

public interface Visitor {
    void visit(Computer computer);
    void visit(Monitor monitor);
}
