package com.open.ai.app.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PromptApiFunction {

    private String promptApi;
    private String specific;
    private String apiFunction;
}
