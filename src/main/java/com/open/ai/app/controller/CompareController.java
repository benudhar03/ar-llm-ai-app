package com.open.ai.app.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.vertexai.gemini.VertexAiGeminiChatModel;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.concurrent.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/compare")
public class CompareController {

    private final OpenAiChatModel openAi;
    private final VertexAiGeminiChatModel gemini;


    @GetMapping
    public Map<String, String> compare(@RequestParam String prompt) throws Exception {
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            var openAiFuture = executor.submit(() -> openAi.call(prompt));
            var geminiFuture = executor.submit(() -> gemini.call(prompt));

            return Map.of(
                    "openai", openAiFuture.get(45, TimeUnit.SECONDS),
                    "gemini", geminiFuture.get(45, TimeUnit.SECONDS)
            );
        }
    }
}
