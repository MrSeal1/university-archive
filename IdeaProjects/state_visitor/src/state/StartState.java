package state;

public class StartState implements GameState{
    @Override
    public void next(GameContext context) {
        context.setState(new Level1State());
    }

    @Override
    public void printStatus() {
        System.out.println("Game started.");
    }
}
