package dip;

public class CharCopier {

    /*public void copy(Keyboard input, Printer output) {
        output.putChar(input.getChar());
    }

    public void copy(Keyboard input, Monitor output) {
        output.putChar(input.getChar());
    }*/

    // ez helyettesíti a fenti kettőt, lehet mindkettőt használni ezzel
    public void copy(Reader input, Writer output) {
        output.putChar(input.getChar());
    }
}
