package Module_2_Design_Patterns.Class_5_Factory.SimpleFactory.MoreThanOneType.Embedding;

public class AIVectorEmbeddingClientFactory {
    public static AIVectorEmbeddingClient getAIVectorEmbedding(String provider){
        if(provider.equalsIgnoreCase("OpenAI")){
            return new OpenAIEmbeddingClient();
        } else if (provider.equalsIgnoreCase("Anthropic")) {
            return new AnthropicEmbeddingClient();
        }
        throw new IllegalArgumentException("Invalid embedding");
    }
}
