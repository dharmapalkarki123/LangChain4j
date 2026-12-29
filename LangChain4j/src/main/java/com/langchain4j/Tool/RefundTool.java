package com.langchain4j.Tool;

import com.langchain4j.dto.RefundDecision;
import com.langchain4j.model.RefundPolicy;
import com.langchain4j.service.RefundService;
import dev.langchain4j.agent.tool.Tool;
import org.springframework.stereotype.Component;

@Component
public class RefundTool {

    private RefundService refundService;

    public RefundTool(RefundService refundService) {
        this.refundService = refundService;
    }



    @Tool("Check whether an order is eligible for a refund based on orderStatus ")
    public RefundDecision CheckEligibility(String orderStatus) {
        System.out.println("Refund Tool Called" +orderStatus);

         RefundPolicy policy= refundService.checkEligibility(orderStatus);

         return new RefundDecision(policy.isEligible(),policy.getMessage());
    }

}
