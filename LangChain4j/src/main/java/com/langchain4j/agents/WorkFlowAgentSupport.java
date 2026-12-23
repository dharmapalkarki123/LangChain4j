package com.langchain4j.agents;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.V;

public interface WorkFlowAgentSupport {


    @Agent
    public String handle(@V("request") String request);

}
