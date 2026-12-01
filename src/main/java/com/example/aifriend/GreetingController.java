package com.example.aifriend;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

// 요청한 웹브라우저에 문자열을 응답합니다.
@RestController
public class GreetingController {

    // 요청주소(URI: 부분주소)를 스프링컨트롤러의 메소드와 매핑
    // 매핑함수는 스프링에 만들어져 있음
    // 요청방법Mapping(/uri) {...}
    // 웹브라우저에서 정보를 서버로 보냄
    // 서버에서 보낸정보를 추출(@RequestParam)
    @GetMapping("/hello")
    public String hello(
            @RequestParam(name = "name", defaultValue = "레이") 
            String name,
            @RequestParam(name = "age", required = false) 
            Integer age) {
        if (age == null) {
            return "안녕, " + name + "! 반가워.";
        }
        return "안녕, " + name + "! " + age + "살이구나.";

    }
}
