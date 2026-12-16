package org.bizzare.ai.engineering.simplerequestapplication;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/")
public class ChatController {

    private final ChatClient chatClient;

    private final List<Message> messages = new ArrayList<>();

    public ChatController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping
    public String index(Model model) {
        model.addAttribute("messages", messages);
        return "chat";
    }

    @PostMapping
    public String chat(@RequestParam("message") String message, Model model) {
        messages.add(new Message("user", message));

        String response = chatClient
                .prompt()
                .user(message)
                .call()
                .content();

        messages.add(new Message("assistant", response));
        model.addAttribute("messages", messages);

        return "chat";
    }

    public record Message(String role, String content) {
    }
}
