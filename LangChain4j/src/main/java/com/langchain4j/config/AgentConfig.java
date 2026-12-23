package com.langchain4j.config;

import com.langchain4j.Tool.OrderTool;
import com.langchain4j.Tool.RefundTool;
import com.langchain4j.agents.OrderAgent;
import com.langchain4j.agents.RefundAgent;
import com.langchain4j.agents.ResponseAgent;
import com.langchain4j.agents.WorkFlowAgentSupport;
import com.langchain4j.listener.DebugAgentListener;
import dev.langchain4j.agentic.AgenticServices;
import dev.langchain4j.model.chat.ChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AgentConfig {

    @Bean
    public OrderAgent orderAgent(ChatModel chatModel,
                                 OrderTool orderTool){
        return AgenticServices
                .agentBuilder(OrderAgent.class)
                .chatModel(chatModel)
                .tools(orderTool)
                .outputKey("orderDetails")
                .build();

    }

@Bean
public RefundAgent refundAgent(ChatModel chatmodel,
                               RefundTool refundTool){
        return AgenticServices
                .agentBuilder(RefundAgent.class)
                .chatModel(chatmodel)
                .tools(refundTool)
                .outputKey("refundDecision")
                .build();
}

@Bean
public ResponseAgent responseAgent(ChatModel chatModel)
{
    return AgenticServices
            .agentBuilder(ResponseAgent.class)
            .chatModel(chatModel)
            .outputKey("finalResponse")
            .build();
}

    @Bean
    public WorkFlowAgentSupport workFlowAgentSupport(OrderAgent orderAgent,
                                                             RefundAgent refundAgent,
                                                             ResponseAgent responseAgent) {
        return AgenticServices
                .sequenceBuilder(WorkFlowAgentSupport.class)
                .subAgents(orderAgent, refundAgent, responseAgent)
                .outputKey("finalResponse")
                .listener(new DebugAgentListener())
                .build();

    }

}
