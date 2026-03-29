package com.open.ai.app.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/ollama")
public class OllamaController {

    private final OllamaChatModel ollama;

    @GetMapping("/ask")
    public String ask(@RequestParam String prompt) {
        return ollama.call(prompt);
    }
}
