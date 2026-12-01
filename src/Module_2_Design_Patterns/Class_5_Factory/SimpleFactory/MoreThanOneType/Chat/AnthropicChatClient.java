package Module_2_Design_Patterns.Class_5_Factory.SimpleFactory.MoreThanOneType.Chat;

public class AnthropicChatClient implements AIChatClient{

    @Override
    public void chat(String prompt) {
        System.out.println("Servicing the request Via Anthropic");
    }

}