package Module_2_Design_Patterns.Class_8_Strategy_Observer.Strategy;

public class CarPathCalculator implements PathCalculator {
    @Override
    public Path calculatePath(String source, String destination) {
        System.out.println("Travelling via Car");
        return new Path(11, 0.45);
    }
}