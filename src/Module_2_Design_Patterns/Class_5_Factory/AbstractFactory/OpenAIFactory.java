package Module_2_Design_Patterns.Class_5_Factory.AbstractFactory;

import Module_2_Design_Patterns.Class_5_Factory.SimpleFactory.MoreThanOneType.Chat.AIChatClient;
import Module_2_Design_Patterns.Class_5_Factory.SimpleFactory.MoreThanOneType.Chat.OpenAIChatClient;
import Module_2_Design_Patterns.Class_5_Factory.SimpleFactory.MoreThanOneType.Embedding.AIVectorEmbeddingClient;
import Module_2_Design_Patterns.Class_5_Factory.SimpleFactory.MoreThanOneType.Embedding.OpenAIEmbeddingClient;

public class OpenAIFactory implements AIClientFactory{
    @Override
    public AIChatClient getAIChatClient() {
        return new OpenAIChatClient();
    }

    @Override
    public AIVectorEmbeddingClient getAIVectorEmbeddingClient() {
        return new OpenAIEmbeddingClient();
    }
}
