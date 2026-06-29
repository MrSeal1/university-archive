package state;

import java.util.Random;

public class Level1State implements GameState{
    @Override
    public void next(GameContext context) {
        Random rand = new Random();
        int chance = rand.nextInt();

        if(chance < 50)
            context.setState(new Level2State());
        else
            context.setState(new EndState());
    }

    @Override
    public void printStatus() {
        System.out.println("Level 1 in progress.");
    }
}
