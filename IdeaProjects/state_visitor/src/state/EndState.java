package state;

public class EndState implements GameState {
    @Override
    public void next(GameContext context) {
        System.out.println("Game Over");
    }

    @Override
    public void printStatus() {
        System.out.println("EndState");
    }
}
