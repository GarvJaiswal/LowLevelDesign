package Module_2_Design_Patterns.Class_8_Strategy_Observer.Observer.ExampleFromFacade;


/** Observer: a service that wants to know whenever an order is placed. */
public interface PlaceOrderSubscriber {
    void onOrderPlaced(String userId);
}
