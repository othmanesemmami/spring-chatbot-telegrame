package org.example.chatbottelegrame.controlleur;

import org.example.chatbottelegrame.agents.AiAgents;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
public class ChatController {
    private ChatClient chatClient;

    @Autowired
    public AiAgents agentAi;

    @GetMapping(value = "/chat", produces = MediaType.TEXT_PLAIN_VALUE)
    public String chat(String query) {
        return this.agentAi.chat(query);
    }
}
