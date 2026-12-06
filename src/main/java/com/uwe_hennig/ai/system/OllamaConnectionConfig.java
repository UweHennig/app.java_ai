/// @(#)OllamaConnectionConfig.java
/// Copyright (c) 2026 Uwe Hennig
/// All rights reserved.
package com.uwe_hennig.ai.system;

import java.net.URI;
import java.time.Duration;
import java.util.Objects;

/// OllamaConnectionConfig
///
/// @author Uwe Hennig
public record OllamaConnectionConfig(String url, Duration connectTimeout, Duration readTimeout) {
    public OllamaConnectionConfig {
        Objects.requireNonNull(url, "Url must not be zero");
        Objects.requireNonNull(connectTimeout, "connectTimeout must not be zero");
        Objects.requireNonNull(readTimeout, "readTimeout must not be zero");

        URI uri = URI.create(url.trim());
        if (uri.getScheme() == null || (!uri.getScheme().equals("http") && !uri.getScheme().equals("https"))) {
            throw new IllegalArgumentException("Url must start with http:// or https:// : " + url);
        }
        if (uri.getHost() == null || uri.getHost().isBlank()) {
            throw new IllegalArgumentException("Url does not contain a valid host: " + url);
        }
        url = uri.toString().replaceAll("/+$", "");

        if (connectTimeout.isNegative() || connectTimeout.isZero()) {
            throw new IllegalArgumentException("connectTimeout must be greater than 0");
        }
        if (readTimeout.isNegative() || readTimeout.isZero()) {
            throw new IllegalArgumentException("readTimeout must be greater than 0");
        }
    }

    public static OllamaConnectionConfig createDefault() {
        return new OllamaConnectionConfig(
            "http://localhost:11434/api/generate",
            Duration.ofSeconds(10),
            Duration.ofMinutes(2)
        );
    }

    public OllamaConnectionConfig withUrl(String url) {
        return new OllamaConnectionConfig(url, this.connectTimeout, this.readTimeout);
    }

    public OllamaConnectionConfig withConnectTimeout(Duration connectTimeout) {
        return new OllamaConnectionConfig(this.url, connectTimeout, this.readTimeout);
    }

    public OllamaConnectionConfig withReadTimeout(Duration readTimeout) {
        return new OllamaConnectionConfig(this.url, this.connectTimeout, readTimeout);
    }
}
