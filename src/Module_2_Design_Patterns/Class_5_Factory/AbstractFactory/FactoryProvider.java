package Module_2_Design_Patterns.Class_5_Factory.AbstractFactory;

public class FactoryProvider {
    public static AIClientFactory getAIClientFactory(String provider){
        if(provider.equalsIgnoreCase("OpenAI")){
            return new OpenAIFactory();
        }
        else if(provider.equalsIgnoreCase("Anthropic")){
            return new AnthropicFactory();
        }

        throw new IllegalArgumentException("Invalid factory provided");
    }
}
