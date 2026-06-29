import state.EndState;
import state.GameContext;
import visitor.Computer;
import visitor.ComputerPart;
import visitor.ConcreteVisitor;
import visitor.Monitor;

public class Main {
    public static void main(String[] args) {

        // State
        GameContext game = new GameContext();
        while( !(game.getState() instanceof EndState) ) {
            game.printStatus();
            game.nextState();
        }


        // Visitor
        ComputerPart computer = new Computer();
        ComputerPart monitor = new Monitor();
        ConcreteVisitor concreteVisitor = new ConcreteVisitor();

        computer.accept(concreteVisitor);
        monitor.accept(concreteVisitor);
    }
}