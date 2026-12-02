package Module_2_Design_Patterns.Class_7_Decorator_Flyweight.Decorator;

public class Espresso implements Coffee {

    @Override
    public int cost() {
        return 100;
    }

    @Override
    public String description() {
        return "Espresso";
    }
}