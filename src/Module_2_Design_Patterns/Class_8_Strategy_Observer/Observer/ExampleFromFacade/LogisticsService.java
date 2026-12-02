package Module_2_Design_Patterns.Class_8_Strategy_Observer.Observer.ExampleFromFacade;

/** Subsystem: shipping. */
public class LogisticsService {
    public void initiateShipping(String orderId) {
        System.out.println("  [Logistics] Initiated shipping for order " + orderId);
    }
}
