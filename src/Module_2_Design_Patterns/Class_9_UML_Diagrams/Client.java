package Module_2_Design_Patterns.Class_9_UML_Diagrams;

/** Car composes its Engine: the client never sees or creates an Engine. */
public class Client {
    public static void main(String[] args) {
        Car car = new Car(); // Sample
        System.out.println(car.start());
    }
}
