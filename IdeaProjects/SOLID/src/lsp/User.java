package lsp;

public class User {
    protected String name;

    public User(String name) {
        this.name = name;
    }

    public void login() {
        System.out.println(name + " logged in.");
    }
}
