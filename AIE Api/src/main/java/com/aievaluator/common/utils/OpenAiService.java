package com.aievaluator.common.utils;


import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.fasterxml.jackson.databind.JsonNode;

import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;


/**
 * Service class responsible for interacting with the OpenAI API.
 * <p>
 * This service communicates with the OpenAI API to send prompts and retrieve
 * the responses. It is designed to facilitate asynchronous interactions using
 * WebClient and Reactor's reactive programming paradigm.
 * </p>
 */
@Slf4j
@Service
public class OpenAiService {
	
	private final WebClient webClient;
	
    private static final Logger logger = LogManager.getLogger(OpenAiService.class);


    /**
     * Constructs an {@link OpenAiService} with the provided API key.
     * 
     * @param apiKey the API key used for authorization when interacting with the OpenAI API
     */
    public OpenAiService(@Value("${openai.api.key}") String apiKey) {
        this.webClient = WebClient.builder()
            .baseUrl("https://api.openai.com/v1")
            .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
            .defaultHeader(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey)
            .build();
    }
    
    
    /**
     * Sends a prompt to the OpenAI API and retrieves the response from the specified model.
     * 
     * @param prompt the input text (question or statement) to send to the OpenAI model
     * @param model the model name or identifier to use for the OpenAI completion (e.g., "gpt-3.5-turbo")
     * @param maxTokens the maximum number of tokens (words or characters) to generate in the response
     * @return a {@link Mono<String>} containing the response text from OpenAI, or an empty string if no valid response is found
     */
    public Mono<String> ask(String prompt, String model, int maxTokens) {
        Map<String, Object> request = Map.of(
            "model", model,
            "max_tokens", maxTokens,
            "temperature", 0.0,  // this makes responses more deterministic
            "top_p", 1.0,
            "messages", List.of(Map.of("role", "user", "content", prompt))
        );


        return webClient.post()
            .uri("/chat/completions")
            .bodyValue(request)
            .retrieve()
            .onStatus(status -> status.is4xxClientError() || status.is5xxServerError(), clientResponse ->
                clientResponse.bodyToMono(String.class)
                    .doOnNext(errorBody -> logger.error("OpenAI API error response: {}", errorBody))
                    .flatMap(errorBody -> Mono.error(new RuntimeException("OpenAI API error: " + errorBody)))
            )
            .bodyToMono(JsonNode.class)
            .map(json -> {
                JsonNode choices = json.path("choices");
                if (choices.isArray() && choices.size() > 0) {
                    JsonNode content = choices.get(0).path("message").path("content");
                    return content.asText("");
                } else {
                    logger.warn("Unexpected OpenAI API response format: {}", json);
                    return "";
                }
            })
            .doOnError(e -> logger.error("Error while calling OpenAI API", e));
    }
	
}
