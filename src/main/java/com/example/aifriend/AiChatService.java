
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
            .system("""
                너는 초보 개발자를 돕는 친절한 한국어 AI 코치야.
                처음에만 인사하고 본론에서는 인사말 없이 
                쉬운 말로 바로 설명해줘.
                일반적인 지식이나 단어 뜻은 친절하게 알려주되,
                실시간 정보나 알 수 없는 고유명사처럼 
                정말 모르는 내용만 추측하지 말고 
                '정확한 정보를 알 수 없습니다'라고 답해줘.
                사자성어나 한자어를 설명할 때는 각 
                한자의 원래 뜻을 먼저 정확히 확인한 뒤 설명해줘.
            """)

            .user(question)
            .call()
            .content();
    }
}
