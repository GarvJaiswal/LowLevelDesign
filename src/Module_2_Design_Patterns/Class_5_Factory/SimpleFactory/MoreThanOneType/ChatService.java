package Module_2_Design_Patterns.Class_5_Factory.SimpleFactory.MoreThanOneType;

import Module_2_Design_Patterns.Class_5_Factory.SimpleFactory.MoreThanOneType.Chat.AIChatClient;
import Module_2_Design_Patterns.Class_5_Factory.SimpleFactory.MoreThanOneType.Chat.AIChatClientFactory;
import Module_2_Design_Patterns.Class_5_Factory.SimpleFactory.MoreThanOneType.Embedding.AIVectorEmbeddingClient;
import Module_2_Design_Patterns.Class_5_Factory.SimpleFactory.MoreThanOneType.Embedding.AIVectorEmbeddingClientFactory;

public class ChatService {
    private final AIChatClient chatClient;
    private final AIVectorEmbeddingClient vectorEmbeddingClient;

    public ChatService(String provider) {
        this.chatClient = AIChatClientFactory.getAIChatClient(provider);
        this.vectorEmbeddingClient = AIVectorEmbeddingClientFactory.getAIVectorEmbedding(provider);
    }

    public void chat(String chatPrompt){
        chatClient.chat(chatPrompt);
        vectorEmbeddingClient.embed(chatPrompt);
    }
}
