package Module_2_Design_Patterns.Class_8_Strategy_Observer.Strategy;

/** Strategy: every way of getting from A to B (car, walk, bike, ...) implements this. */
public interface PathCalculator {
    Path calculatePath(String source, String destination);
}