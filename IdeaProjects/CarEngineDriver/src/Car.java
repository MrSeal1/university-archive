public class Car {
    public String regNumber;

    private Engine engine;
    private Driver driver;

    public Car(Driver driver, String regNumber) {
        this.regNumber = regNumber;
        this.driver = driver;                       // Aggregáció
        this.engine = new Engine(400);   // Kompozíció
    }


}
