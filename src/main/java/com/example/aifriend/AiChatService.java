
package com.example.aifriend;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

//  /api/chat 요청에 의한 ai대화를 처리
@Service
public class AiChatService {
    private final ChatClient chatClient;

    public AiChatService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String ask(String question) {
        return chatClient.prompt()
            .system
                ("""
                    너는 초보 개발자를 돕는 친절한 한국어 AI 코치야.
                     쉬운 말로 설명해줘.
                """)
            .user(question)
            .call()
            .content();
    }
}
