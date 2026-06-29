public class Text {

    String text;

    public void setText(String text) {
        this.text = text;
    }

    public String getText() {
        return this.text;
    }

    public void appendText(String newText) {
        this.text += newText;
    }

    public String replace(String what, String word) {
        if(text.contains(what)) {
            text = text.replace(what, word);
        }
        return text;
    }

    public void printText() {
        System.out.println(this.text);
    }
}
