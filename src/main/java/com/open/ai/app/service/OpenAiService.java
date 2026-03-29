package com.open.ai.app.service;

import com.open.ai.app.model.*;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.ai.converter.ListOutputConverter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.convert.support.DefaultConversionService;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OpenAiService {

    @Autowired
    private RestTemplate restTemplate;

    @Value("${openai.model}")
    private String model;

    @Value("${openai.max-completions}")
    private int maxCompletions;

    @Value("${openai.temperature}")
    private double temperature;

    @Value("${openai.max_tokens}")
    private int maxTokens;

    @Value("${openai.api.url}")
    private String apiUrl;

    private final ChatClient chatClient;


    public OpenApiResponse createPromptApiResponse(OpenApiRequest openApiRequest) {
        final PromptApiFunction promptApiFunction = promptFunctionOperation(openApiRequest);
        return applyPromptApi(promptApiFunction);
    }

    private PromptApiFunction promptFunctionOperation(OpenApiRequest openApiRequest) {
        return PromptApiFunction.builder()
                .apiFunction(openApiRequest.getApiRequest())
                .specific(openApiRequest.getSpecific())
                .promptApi(openApiRequest.getUserName())
                .build();
    }

    private OpenApiResponse applyPromptApi(PromptApiFunction promptApiFunction) {
        return OpenApiResponse.builder()
                .openApi(promptApiFunction.getApiFunction() + promptApiFunction.getSpecific())
                .build();
    }

    public String openAPIChatPrompt(String prompt) {
        ChatBotRequest request = new ChatBotRequest(model,
                List.of(new Message("user", prompt)), maxCompletions, temperature, maxTokens);
        final ChatBotResponse chatBotResponse =
                restTemplate.postForObject(apiUrl, request, ChatBotResponse.class);
        return chatBotResponse.getChoices().stream()
                .map(choice -> choice.getMessage().getContent())
                .collect(Collectors.joining("\n"));
    }


    public String openAPIGenerateStream(String message) {
        String msg = """
                List of 5 most important feature of {message}
                """;
        PromptTemplate promptTemplate = new PromptTemplate(msg);
        Prompt prompt = promptTemplate.create(Map.of("OPENAI", message));
        final ChatResponse chatResponse =
                chatClient.prompt(prompt).call().chatResponse();
        return chatResponse.getResult().getOutput().getContent();
    }

    public List<String> openAPIGenerateListStream(String message) {
        ListOutputConverter listOutputConverter = new ListOutputConverter(new DefaultConversionService());
        String msg = """
                List of 5 most important feature of {message}.
                {format}
                """;
        PromptTemplate promptTemplate = new PromptTemplate(msg);
        Prompt prompt = promptTemplate.create(Map.of("sports",message, "format",listOutputConverter.getFormat()));
        final ChatResponse chatResponse =
                chatClient.prompt(prompt).call().chatResponse();
        return listOutputConverter.convert(chatResponse.getResult().getOutput().getContent());
    }

    public PlayerInfoResponse openAPIGeneratePlayerInfoStream(String message) {
        BeanOutputConverter<PlayerInfoResponse> beanOutputConverter = new BeanOutputConverter<>(PlayerInfoResponse.class);
        String msg = """
                Generate a list of Career achievements for the sportsperson {sports}.\s
                Include the Player as the key and achievements as the value for it
                {format}
                """;
        PromptTemplate promptTemplate = new PromptTemplate(msg);
        Prompt prompt = promptTemplate.create(Map.of("sports",message, "format",beanOutputConverter.getFormat()));
        final ChatResponse chatResponse =
                chatClient.prompt(prompt).call().chatResponse();
        return beanOutputConverter.convert(chatResponse.getResult().getOutput().getContent());
    }
}
