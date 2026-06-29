package lsp;

public class Admin extends User {

    public Admin(String name) {
        super(name);
    }

    public void deleteUser(User user) {
        System.out.println(name + " deleted: " + user.name);

    }
}
