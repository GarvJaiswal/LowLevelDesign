package Module_2_Design_Patterns.Class_5_Factory.SimpleFactory.MoreThanOneType.Chat;

/**
 * Simple Factory: one static method that picks the concrete class from an input.
 * The if-else still exists, but in ONE place instead of in every client.
 */
public class AIChatClientFactory {
    public static AIChatClient getAIChatClient(String providerName) {
        if (providerName.equalsIgnoreCase("OpenAI")) {
            return new OpenAIChatClient();
        } else if (providerName.equalsIgnoreCase("Anthropic")) {
            return new AnthropicChatClient();
        }
        throw new IllegalArgumentException("invalid aichat");
    }
}
