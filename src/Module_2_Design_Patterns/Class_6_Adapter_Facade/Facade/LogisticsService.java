package Module_2_Design_Patterns.Class_6_Adapter_Facade.Facade;


/** Subsystem: shipping. */
public class LogisticsService {
    public void initiateShipping(String orderId) {
        System.out.println("  [Logistics] Initiated shipping for order " + orderId);
    }
}
