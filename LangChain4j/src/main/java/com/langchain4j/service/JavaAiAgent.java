package com.langchain4j.service;

import dev.langchain4j.service.spring.AiService;

@AiService
public interface JavaAiAgent {

    String chat(String message);
}
