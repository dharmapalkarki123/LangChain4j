package com.langchain4j.dto;

public record RefundDecision(

        boolean eligible,
        String reason

) {
}
