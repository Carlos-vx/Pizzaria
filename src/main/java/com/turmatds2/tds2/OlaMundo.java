package com.turmatds2.tds2;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OlaMundo {
    
    @GetMapping("/abacaxi")

    public String hello () {
        return "Ola,aluno!";
    }
}
