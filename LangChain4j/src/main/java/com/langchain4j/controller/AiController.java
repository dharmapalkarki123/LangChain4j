package com.langchain4j.controller;

import com.langchain4j.agents.WorkFlowAgentSupport;
import com.langchain4j.service.JavaAiAgent;
import com.langchain4j.service.OrderSupportAIAgent;
import dev.langchain4j.agentic.supervisor.SupervisorAgent;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ai/ai-support")
public class AiController {

    private JavaAiAgent agent;
    private WorkFlowAgentSupport agentSupport;

    private OrderSupportAIAgent orderSupportAIAgent;

    private final SupervisorAgent supervisorAgent;

    public AiController(JavaAiAgent agent,OrderSupportAIAgent orderSupportAIAgent,SupervisorAgent supervisorAgent) {
        this.agent = agent;
        this.orderSupportAIAgent = orderSupportAIAgent;
        this.supervisorAgent = supervisorAgent;

    }

    @GetMapping
    public String chat(@RequestParam String message){
        return agent.chat(message);
    }

    @GetMapping("/order")
    public String Orderchat(@RequestParam String message){
        return orderSupportAIAgent.chat(message);
    }

    @GetMapping("/workflow")
    public String workflowSupport(
            @RequestParam String request) {
        return agentSupport.handle(request);

    }


@GetMapping("/supervisor")
    public String superVisorSupport(@RequestParam String request) {
        return supervisorAgent.invoke(request);

    }

}
