package com.langchain4j.controller;

import com.langchain4j.service.JavaAiAgent;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ai/ai-support")
public class AiController {

    private JavaAiAgent agent;

    public AiController(JavaAiAgent agent){
        this.agent = agent;
    }

    @GetMapping
    public String chat(@RequestParam String message){
        return agent.chat(message);
    }


}
