package Module_2_Design_Patterns.Class_8_Strategy_Observer.Observer.ExampleFromFacade;

/** Subsystem: billing. */
public class InvoiceService {
    public void generateInvoice(String customerName, String orderDetails) {
        System.out.println("  [Invoice]   Generating invoice for " + customerName + ": " + orderDetails);
    }
}