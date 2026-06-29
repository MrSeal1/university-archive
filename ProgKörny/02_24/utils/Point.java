package utils;

public class Point {
    int x;
    int y;

    public void setX(int x) {
        this.x = x;
    }
    public int getX() {
        return x;
    }
    
    public void setY(int y) {
        this.y = y;
    }
    public int getY() {
        return y;
    }

    public void move(int dx, int dy) {
        x += dx;
        y += dy;
    }

    public void mirror(int cx, int cy) {
        x = 2*cx-x;
        y = 2*cy-y;
    }
}
