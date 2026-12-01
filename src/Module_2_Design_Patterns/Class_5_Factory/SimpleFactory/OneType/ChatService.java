package Module_2_Design_Patterns.Class_5_Factory.SimpleFactory.OneType;

import Module_2_Design_Patterns.Class_5_Factory.SimpleFactory.OneType.Chat.AIChatClientFactory;
import Module_2_Design_Patterns.Class_5_Factory.SimpleFactory.OneType.Chat.AIChatClient;

public class ChatService {
    private final AIChatClient client;

    public ChatService(String provider) {
        this.client = AIChatClientFactory.getAIChatClient(provider);
    }

    public void chat(String chatPrompt){
        client.chat(chatPrompt);
    }
}
