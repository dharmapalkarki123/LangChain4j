package com.langchain4j.controller;

import com.langchain4j.service.JavaAiAgent;
import com.langchain4j.service.OrderSupportAIAgent;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ai/ai-support")
public class AiController {

    private JavaAiAgent agent;

    private OrderSupportAIAgent orderSupportAIAgent;

    public AiController(JavaAiAgent agent,OrderSupportAIAgent orderSupportAIAgent) {
        this.agent = agent;
        this.orderSupportAIAgent = orderSupportAIAgent;
    }

    @GetMapping
    public String chat(@RequestParam String message){
        return agent.chat(message);
    }

    @GetMapping("/order")
    public String Orderchat(@RequestParam String message){
        return orderSupportAIAgent.chat(message);
    }



}
