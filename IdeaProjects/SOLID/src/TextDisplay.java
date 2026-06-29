public class TextDisplay {

    private NewText newText;

    public TextDisplay(NewText newText) {
        this.newText = newText;
    }

    public void printText() {
        System.out.println(this.newText.getText());
    }

    public void printTextWordByWord() {
        for(String s : newText.getText().split(" ")) {
            System.out.println(s);
        }
    }

    public void printTextUppercase() {
        System.out.println(newText.getText().toUpperCase());
    }
}
