
package com.example.aifriend;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;


@RestController 
public class CalcController {
    
    @GetMapping("/calc")
    public String calc() {
        int result = 8 / 2 *( 2 + 2 );
        return "8 / 2 ( 2 + 2 ) = " + result;
    }
    
}
