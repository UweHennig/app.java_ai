/// @(#)JsonRequest.java
/// Copyright (c) 2026 Uwe Hennig
/// All rights reserved.
package com.uwe_hennig.ai.request;

import com.uwe_hennig.ai.system.OllamaModelConfig;
import com.uwe_hennig.ai.system.OllamaRequestConfig;

import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.node.ObjectNode;

/// JsonRequest
///
/// @author Uwe Hennig
public class JsonRequest {
    private final ObjectMapper mapper = new ObjectMapper();
    private OllamaModelConfig modelConfig;
    private OllamaRequestConfig requestConfig;

    public JsonRequest(OllamaModelConfig modelConfig, OllamaRequestConfig requestConfig) {
        assert modelConfig != null : "invalid parameter modelConfig must not be null!";
        assert requestConfig != null : "invalid parameter requestConfig must not be null!";
        this.modelConfig = modelConfig;
        this.requestConfig = requestConfig;
    }

    public String generate(String system, String prompt) {
        ObjectNode root = mapper.createObjectNode();

        root.put("model", modelConfig.model());
        root.put("prompt", prompt);

        if (system != null) {
            root.put("system", system);
        }
        if (requestConfig.stream() != null) {
            root.put("stream", requestConfig.stream());
        }
        if (requestConfig.keepAlive() != null) {
            root.put("keep_alive", requestConfig.keepAlive());
        }

        ObjectNode options = root.putObject("options");
        if (modelConfig.numCtx() != null) {
            options.put("num_ctx", modelConfig.numCtx());
        }
        if (modelConfig.temperature() != null) {
            options.put("temperature", modelConfig.temperature());
        }
        if (modelConfig.topP() != null) {
            options.put("top_p", modelConfig.topP());
        }

        return mapper.writeValueAsString(root);
    }

}
