package prototype;

public class Monster implements Cloneable {
    private String name;
    private String race;

    @Override
    protected Object clone() {
        Object object;
        try {
            object = super.clone();
        } catch (CloneNotSupportedException e) {
            object = null;
        }
        return object;
    }
}
