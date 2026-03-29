package com.open.ai.app.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.vertexai.gemini.VertexAiGeminiChatModel;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/gemini")
public class GeminiController {

    private final VertexAiGeminiChatModel gemini;

    @GetMapping("/ask")
    public String ask(@RequestParam String prompt) {
        return gemini.call(prompt);
    }
}
