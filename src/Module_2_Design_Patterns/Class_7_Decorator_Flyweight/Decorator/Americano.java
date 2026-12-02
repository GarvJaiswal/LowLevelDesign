package Module_2_Design_Patterns.Class_7_Decorator_Flyweight.Decorator;

public class Americano implements Coffee{
    @Override
    public int cost() {
        return 150;
    }

    @Override
    public String description() {
        return "Americano";
    }
}
