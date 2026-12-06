/// @(#)OllamaRequestConfig.java
/// Copyright (c) 2026 Uwe Hennig
/// All rights reserved.
package com.uwe_hennig.ai.system;

/// OllamaRequestConfig
///
/// @author Uwe Hennig
public record OllamaRequestConfig(Boolean stream, Integer keepAlive) {
    public OllamaRequestConfig {
        stream = defaultIfNull(stream, false);
        keepAlive = defaultIfNull(keepAlive, 30);
    }

    public static OllamaRequestConfig createDefault() {
        return new OllamaRequestConfig(false, 300);
    }

    public OllamaRequestConfig withParameters(Boolean stream, Integer keepAlive) {
        return new OllamaRequestConfig(stream, keepAlive);
    }

    private static <T> T defaultIfNull(T value, T defaultValue) {
        return value != null ? value : defaultValue;
    }
}
