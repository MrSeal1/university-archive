package dip;

public class Printer implements Writer {
    @Override
    public void putChar(char c) {
        System.out.println(c);
    }
}
