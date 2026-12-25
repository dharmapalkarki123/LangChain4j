package com.langchain4j.config;

import com.langchain4j.Tool.OrderTool;
import com.langchain4j.Tool.RefundTool;
import com.langchain4j.Tool.ShippingTool;
import com.langchain4j.agents.*;
import com.langchain4j.listener.DebugAgentListener;
import dev.langchain4j.agentic.AgenticServices;
import dev.langchain4j.agentic.supervisor.SupervisorAgent;
import dev.langchain4j.agentic.supervisor.SupervisorResponseStrategy;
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

//    @Bean
//    public WorkFlowAgentSupport workFlowAgentSupport(OrderAgent orderAgent,
//                                                             RefundAgent refundAgent,
//                                                             ResponseAgent responseAgent) {
//        return AgenticServices
//                .sequenceBuilder(WorkFlowAgentSupport.class)
//                .subAgents(orderAgent, refundAgent, responseAgent)
//                .outputKey("finalResponse")
//                .listener(new DebugAgentListener())
//                .build();
//
//    }


    @Bean
    public ShippingAgent shippingAgent(
            ChatModel chatModel,
            ShippingTool shippingTool) {

        return AgenticServices
                .agentBuilder(ShippingAgent.class)
                .chatModel(chatModel)
                .tools(shippingTool)
                .outputKey("shippingDetails")
                .build();
    }

    @Bean
    public SupervisorAgent superVisorAgent(
            ChatModel chatModel,
            OrderAgent orderAgent,
            RefundAgent refundAgent,
            ResponseAgent responseAgent,
            ShippingAgent shippingAgent) {

        return AgenticServices
                .supervisorBuilder()
                .chatModel(chatModel)
                .subAgents(orderAgent,
                        refundAgent,
                        responseAgent,
                        shippingAgent)
                .responseStrategy(SupervisorResponseStrategy.LAST)
                .build();
    }

}
