package Module_2_Design_Patterns.Class_5_Factory.AbstractFactory;

import Module_2_Design_Patterns.Class_5_Factory.SimpleFactory.MoreThanOneType.Chat.AIChatClient;
import Module_2_Design_Patterns.Class_5_Factory.SimpleFactory.MoreThanOneType.Chat.AnthropicChatClient;
import Module_2_Design_Patterns.Class_5_Factory.SimpleFactory.MoreThanOneType.Embedding.AIVectorEmbeddingClient;
import Module_2_Design_Patterns.Class_5_Factory.SimpleFactory.MoreThanOneType.Embedding.AnthropicEmbeddingClient;

public class AnthropicFactory implements AIClientFactory{
    @Override
    public AIChatClient getAIChatClient() {
        return new AnthropicChatClient();
    }

    @Override
    public AIVectorEmbeddingClient getAIVectorEmbeddingClient() {
        return new AnthropicEmbeddingClient();
    }
}
