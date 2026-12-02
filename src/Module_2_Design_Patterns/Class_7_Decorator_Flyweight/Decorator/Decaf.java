package Module_2_Design_Patterns.Class_7_Decorator_Flyweight.Decorator;

public class Decaf implements Coffee {

    @Override
    public int cost() {
        return 120;
    }

    @Override
    public String description() {
        return "Decaf";
    }
}