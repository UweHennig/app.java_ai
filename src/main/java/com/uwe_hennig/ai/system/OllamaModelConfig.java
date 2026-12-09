/// @(#)OllamaModelOptions.java
/// Copyright (c) 2026 Uwe Hennig
/// All rights reserved.
package com.uwe_hennig.ai.system;

/// OllamaModelOptions
///
/// @author Uwe Hennig
public record OllamaModelConfig(String model, Integer numCtx, Double temperature, Double topP) {
    public OllamaModelConfig {
        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException("The model name must not be left blank");
        }
        model = model.trim();

        if (numCtx != null && numCtx <= 0) {
            throw new IllegalArgumentException("numCtx must be greater than 0");
        }
        if (temperature != null && temperature < 0.0) {
            throw new IllegalArgumentException("temperature must not be negative");
        }
        if (topP != null && (topP <= 0.0 || topP > 1.0)) {
            throw new IllegalArgumentException("topP must lie in the interval (0.0, 1.0]");
        }
    }

    public static OllamaModelConfig createDefault() {
        //return new OllamaModelConfig("qwen2.5-coder:14b", 8192, 0.7D, 0.85D);
        return new OllamaModelConfig("qwen2.5-coder:14b", 8192, 0.7D, 0.85D);
    }

    public OllamaModelConfig withNumCtx(Integer numCtx) {
        return new  OllamaModelConfig(this.model, numCtx, this.temperature, this.topP);
    }

    public OllamaModelConfig withTemperature(Double temperature) {
        return new  OllamaModelConfig(this.model, this.numCtx, temperature, this.topP);
    }

    public OllamaModelConfig withTopP(Double topP) {
        return new  OllamaModelConfig(this.model, this.numCtx, this.temperature, topP);
    }
}
