public class Animal {

    String name;

    public Animal() {
        System.out.println("Default constructor invoked");
    }

    public Animal(String name) {
        this.name = name;
        System.out.println(this.name);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
