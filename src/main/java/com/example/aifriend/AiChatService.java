/* 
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
                .user(question)
                .call()
                .content();
    }
}

-------------------------------------------------------------
 
@RestController 
public class ChatController {

    // 1. 채팅클라이언트(챗봇웹화면같은)선언
    private final ChatClient chatClient;

    // 2. 생성자에서 채팅클라이언트 초기화
   public ChatController(ChatClient.Builder builder) {
       this.chatClient = builder.build();
  }

    // 3. Get방법 채팅매핑함수 정의
    // 웹브라우저의 질문을 받는다.
  @GetMapping("/chat")
  public String chat() {
  
  // 4. 채팅프롬프트 작성
  // 5. 시스템 프롬프트 작성및 등록
   var prompt = chatClient.prompt();
 
  // 6. 유저 프롬프트(실제 하고 질문) 작성및 등록
   String question = "안녕하세요!";
   var aiRes = prompt.user(question);
  
  // 7. AI서버로 전송 응답대기
   var result = aiRes.call();
  
  // 8. ai응답내용 출력
   String callContent = result.content();
   
  // 9. 또는 요청한 웹브라우저(웹클라이언트)에게 ai결과 응답보냄
   return callContent;
  
   }
}

 */