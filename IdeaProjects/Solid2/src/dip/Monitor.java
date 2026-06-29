package dip;

public class Monitor implements Writer{
    @Override
    public void putChar(char c) {
        System.out.println(c);
    }
}
