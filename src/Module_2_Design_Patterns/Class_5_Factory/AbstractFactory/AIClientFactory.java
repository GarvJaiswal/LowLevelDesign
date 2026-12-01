package Module_2_Design_Patterns.Class_5_Factory.AbstractFactory;

import Module_2_Design_Patterns.Class_5_Factory.SimpleFactory.MoreThanOneType.Chat.AIChatClient;
import Module_2_Design_Patterns.Class_5_Factory.SimpleFactory.MoreThanOneType.Embedding.AIVectorEmbeddingClient;

public interface AIClientFactory {
    AIChatClient getAIChatClient();
    AIVectorEmbeddingClient getAIVectorEmbeddingClient();
}
