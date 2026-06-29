public class feladat2 {

    String x;
    int y;
    
    // ...
    @Override
    public boolean equals(Object obj) {
        if(obj == null) {
            return false;
        }

        if(!(obj instanceof feladat2)) {
            return false;
        }

        feladat2 that = (feladat2)obj;

        return this.x == that.x && this.y == that.y;
    }

    // ...
}
