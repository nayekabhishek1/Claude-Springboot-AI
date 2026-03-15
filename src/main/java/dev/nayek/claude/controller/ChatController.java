package dev.nayek.claude.controller;

import dev.nayek.claude.service.GeneratedCodeService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ChatController {

    private final ChatClient chatClient;
    private final GeneratedCodeService generatedCodeService;


    public ChatController(ChatClient.Builder builder, GeneratedCodeService generatedCodeService) {
        this.chatClient = builder
                .defaultSystem("""
                You are helpful AI assistant for writing code. Each class or method you are
                asked to generate should have a supporting test class to cover that method or
                methods. Please include each test in the result.
                Please generate concise and readable code geared towards beginners.
                """).build();

        this.generatedCodeService = generatedCodeService;
    }

    @GetMapping("/")
    public Code chat() {
        Code response = chatClient.prompt()
                .user("""
                        Generate a Java class that contains math operations.
                        Please contain more than just the basic 4 arithmetic operations.
                        """)
                .call()
                .entity(Code.class);
        generatedCodeService.writeToFile(new String[]{response.code(),response.test()});
        return response;

    }

    public record Code(String code, String test) {
    }
}
