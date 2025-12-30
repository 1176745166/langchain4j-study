package com.wzh.study.service;

import reactor.core.publisher.Flux;

/**
 * @author wzh
 */
public interface ChatAssistant
{
    String chat(String prompt);

    Flux<String> chatFlux(String prompt);
}
