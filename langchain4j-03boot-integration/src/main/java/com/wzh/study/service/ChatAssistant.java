package com.wzh.study.service;

import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;
import org.springframework.stereotype.Service;

/**
 * @author wzh
 */
@AiService
public interface ChatAssistant
{
    String chat(String prompt);
}
