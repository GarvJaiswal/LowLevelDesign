package Module_2_Design_Patterns.Class_8_Strategy_Observer.Observer.ExampleFromFacade;

public class RecommendationService implements PlaceOrderSubscriber {
    public void updateRecommendations(String userId) {
        System.out.println("  [Recommend] Updated recommendations for " + userId);
    }

    public RecommendationService(Amazon amazon) {
        amazon.subscribe(this);
    }

    @Override
    public void onOrderPlaced(String userId) {
        updateRecommendations(userId);
    }
}