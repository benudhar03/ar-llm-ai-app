package com.open.ai.app.controller;

import com.open.ai.app.model.OpenApiRequest;
import com.open.ai.app.model.OpenApiResponse;
import com.open.ai.app.model.PlayerInfoResponse;
import com.open.ai.app.service.OpenAiService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/open/ai")
@RequiredArgsConstructor
public class OpenAiController {

    private final OpenAiService openAiService;

    @PostMapping("/prompt")
    public ResponseEntity<OpenApiResponse> createPromptApiResponse(@RequestBody OpenApiRequest openApiRequest) {
        return new ResponseEntity<>(openAiService.createPromptApiResponse(openApiRequest), HttpStatus.CREATED);
    }

    @PostMapping("/chat")
    public ResponseEntity<String> openAPIChatPrompt(@RequestParam("prompt") String prompt) {
        return new ResponseEntity<>(openAiService.openAPIChatPrompt(prompt), HttpStatus.OK);
    }

    @GetMapping("/generateStream")
    public ResponseEntity<String> openAPIGenerateStream(@RequestParam(value = "message", defaultValue = "Tell me a joke") String message) {
        return new ResponseEntity<>(openAiService.openAPIGenerateStream(message), HttpStatus.OK);
    }

    @GetMapping("/generateListStream")
    public ResponseEntity<List<String>> openAPIGenerateListStream(@RequestParam(value = "message", defaultValue = "Tell me a joke") String message) {
        return new ResponseEntity<>(openAiService.openAPIGenerateListStream(message), HttpStatus.OK);
    }

    @GetMapping("/generatePlayerStream")
    public ResponseEntity<PlayerInfoResponse> openAPIGeneratePlayerInfoStream(@RequestParam(value = "message", defaultValue = "Tell me a joke") String message) {
        return new ResponseEntity<>(openAiService.openAPIGeneratePlayerInfoStream(message), HttpStatus.OK);
    }

}
