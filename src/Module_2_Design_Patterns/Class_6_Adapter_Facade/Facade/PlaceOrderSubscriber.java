package Module_2_Design_Patterns.Class_6_Adapter_Facade.Facade;


/** Observer: a service that wants to know whenever an order is placed. */
public interface PlaceOrderSubscriber {
    void onOrderPlaced(String userId);
}
