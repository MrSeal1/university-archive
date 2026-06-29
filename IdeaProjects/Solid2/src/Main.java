import dip.*;
import singleton.Singleton;

public class Main {
    public static void main(String[] args) {
        // DIP
        Reader reader = new Keyboard();
        Writer writer = new Printer();
        CharCopier charCopier = new CharCopier();

        charCopier.copy(reader, writer);


        //SINGLETON
        Singleton singleton1 = Singleton.getInstance();
        Singleton singleton2 = Singleton.getInstance();

        System.out.println(singleton1 == singleton2); // True
    }
}