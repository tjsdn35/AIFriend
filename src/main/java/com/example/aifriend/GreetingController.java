package com.example.aifriend;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

// 요젗한 웹브라우저에 문자열을 응답합니다.
@RestController
public class GreetingController {

    // 요청주소(URI: 부분주소)를 스프링컨트롤러의 메소드와 매핑
    // 매핑함수는 스프링에 만들어져 있음
    // 요청방법Mapping(/uri) {...}
    @GetMapping("/hello")
    public String hello() {
        return "안녕, 나는 너의 AI 친구야!";
    }
}
