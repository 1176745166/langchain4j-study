package com.wzh.study.service;

import reactor.core.publisher.Flux;

/**
 * @author wzh
 */
public interface McpService
{
    Flux<String> chat(String question);
}
