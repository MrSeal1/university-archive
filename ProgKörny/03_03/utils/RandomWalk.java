package utils;

import java.util.Objects;
import java.util.Random;

public class RandomWalk {
    public int x;
    public int y;

    public RandomWalk(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // getter, setter
    public void Walk() {
        Random rnd = new Random();
        int direction = rnd.nextInt(1, 5);

        if(direction == 1) {
            x+=1; 
        }
        else if(direction == 2) {
            x-=1;
        }
        else if(direction == 3) {
            y+=1;
        }
        else {
            y-=1;
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("A pont koordinátái: ");
        sb.append(x);
        sb.append(" ");
        sb.append(y);

        return sb.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if(obj == null) {
            return false;
        }

        if(!(obj instanceof RandomWalk)) {
            return false;
        }

        RandomWalk that = (RandomWalk)obj;

        return this.x == that.x && this.y == that.y;
    }

    @Override
    public final int hashCode() {
        return Objects.hash(x,y);
    }
}