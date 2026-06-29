package state;

public interface GameState {
    void next(GameContext context);
    void printStatus();
}
