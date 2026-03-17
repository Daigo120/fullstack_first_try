package com.holamundo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class holamundocontroller {

    @GetMapping("/hola")
    public String holaMundo(){
        return "HOLA MUNDO!";
    }
}
