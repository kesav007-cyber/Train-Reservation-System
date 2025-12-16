public class Passenger extends Person {
    private int age;

    public Passenger(String name, int age) {
        super(name); // Inheritance
        this.age = age;
    }

    public int getAge() { return age; }
}
