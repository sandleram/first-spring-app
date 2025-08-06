package com.dev.first_spring_app;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


// Stateless -> a cada nova resquisição eu recebo todas informações que eu precis para aquela funcionalidade que o cliente está pedindo , (login / senha -> token)
// Statefull -> o estado de cada cliente mantido no servidor (envia somente uma vez autenticação)

@RestController
@RequestMapping("/hello-world") //endpoint
public class HelloWorldController {


    //@GetMapping("/get") //GET /hello-world/get
    @GetMapping
    public String helloWorld(){
        return "Hello World!";
    }

}
