package Module_2_Design_Patterns.Class_5_Factory.SimpleFactory.MoreThanOneType;

import java.util.Scanner;

public class Client {
    public static void main() {
//        ChatService chatService = new ChatService(new OpenAIChatClient());
//        chatService.chat("Hello");
        Scanner sc = new Scanner(System.in);
        String provider = sc.nextLine();

        ChatService chatService = new ChatService(provider);
        chatService.chat("Hello");

    }
}

