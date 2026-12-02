package Module_2_Design_Patterns.Class_6_Adapter_Facade.Facade;


/** Subsystem: billing. */
public class InvoiceService {
    public void generateInvoice(String customerName, String orderDetails) {
        System.out.println("  [Invoice]   Generating invoice for " + customerName + ": " + orderDetails);
    }
}