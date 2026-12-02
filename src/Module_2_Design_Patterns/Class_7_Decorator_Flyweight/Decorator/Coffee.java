package Module_2_Design_Patterns.Class_7_Decorator_Flyweight.Decorator;

/** Component: what every coffee -- plain or decorated -- can do. */
public interface Coffee {
    int cost();
    String description();
}