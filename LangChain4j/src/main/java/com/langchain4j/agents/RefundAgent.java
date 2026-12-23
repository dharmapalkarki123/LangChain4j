package com.langchain4j.agents;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface RefundAgent {

    @UserMessage("""
            The customer request is:

            {{request}}

            Extract the order ID from the request.

            Use the available tool to get
            the real order details.

            Return the complete order details only.
            """)

    @Agent(
            outputKey = "refundDecision",
            description = "Check refund eligibility"
    )
    String checkedRefund(@V("request") String request,@V("orderDetails") String orderDetails);

}
