package state;

public class Level2State implements GameState {
    @Override
    public void next(GameContext context) {
        context.setState(new EndState());
    }

    @Override
    public void printStatus() {
        System.out.println("Level 2 in progress.");
    }
}
