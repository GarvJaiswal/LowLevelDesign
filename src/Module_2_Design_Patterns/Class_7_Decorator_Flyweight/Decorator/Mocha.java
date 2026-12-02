package Module_2_Design_Patterns.Class_7_Decorator_Flyweight.Decorator;

public class Mocha extends Condiment{

    public Mocha(Coffee coffee) {
        super(coffee);
    }

    @Override
    public int cost() {
        return coffee.cost() + 50;
    }

    @Override
    public String description() {
        return coffee.description() + " with Mocha";
    }
}
