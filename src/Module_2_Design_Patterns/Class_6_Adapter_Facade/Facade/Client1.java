package Module_2_Design_Patterns.Class_6_Adapter_Facade.Facade;


/** One client of the facade -- e.g. the website checkout. */
public class Client1 {
    public static void main(String[] args) {
        Amazon amazon = new Amazon();
        System.out.println("Website checkout:");
        amazon.placeOrder("ORD-1001", "Rehber", "ITEM-IPHONE", "iPhone: 1");
    }
}
