
package com.example.aifriend;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class AiChatService {
    private final ChatClient chatClient;

    public AiChatService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String ask(String question) {
        return chatClient.prompt()
           /* .system("""
                너는 초보 개발자를 돕는 친절한 한국어 코치야. 
                어려운 용어는 먼저 풀어서 설명해.
            """)  */
            .user(question)
            .call()
            .content();
    }
}

 