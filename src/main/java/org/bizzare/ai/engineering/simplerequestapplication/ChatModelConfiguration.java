package org.bizzare.ai.engineering.simplerequestapplication;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatModelConfiguration {

    /// Bean method that instantiate ChatClient
    /// @param chatClientBuilder builder of ChatClient (for some reason IntelliJ IDEA keeps warning that ChatClient.Builder bean cannot be autowired, just  ignore it)
    /// @param systemPrompt system prompt from application.yaml
    /// @return configured ChatClient
    @Bean
    public ChatClient defaultChatClient(ChatClient.Builder chatClientBuilder, @Value("${application.system-prompt}") String systemPrompt) {
        return chatClientBuilder
                .defaultSystem(systemPrompt)
                .defaultAdvisors(new SimpleLoggerAdvisor(
                        _ -> "NOOP for Chat Request",
                        chatResponse -> {
                            Integer totalTokens = chatResponse.getMetadata().getUsage().getTotalTokens();
                            return "Total tokens: " + totalTokens;
                        },
                        0
                ))
                .defaultTools(new DateTimeTool())
                .build();
    }

}
