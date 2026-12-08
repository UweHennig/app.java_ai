/// @(#)OllamaClientTest.java
/// Copyright (c) 2026 Uwe Hennig
/// All rights reserved.
package com.uwe_hennig.ai.client;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.fail;

import java.io.IOException;
import java.nio.file.Path;

import org.junit.Ignore;
import org.junit.Test;

import com.uwe_hennig.ai.request.SystemReviewPrompt;
import com.uwe_hennig.ai.system.OllamaConnectionConfig;
import com.uwe_hennig.ai.system.OllamaModelConfig;
import com.uwe_hennig.ai.system.OllamaRequestConfig;

/// OllamaClientTest
///
/// This class represents a client for interacting with the Ollama AI system.
/// It provides methods to send requests and handle responses from the Ollama server.
///
/// @author Uwe Hennig
///
@Ignore
public class OllamaClientTest {
    @Test
    public void testClient() {
        try {
            OllamaConnectionConfig connectionConfig = OllamaConnectionConfig.createDefault();
            OllamaModelConfig modelConfig = OllamaModelConfig.createDefault();
            OllamaRequestConfig requestConfig = OllamaRequestConfig.createDefault();

            Path sourceFile = Path.of("src", "main", "java")
                .resolve(OllamaClient.class.getName().replace('.', '/') + ".java");

            OllamaClient client = new OllamaClient(connectionConfig, modelConfig, requestConfig);

            String result = client.send(SystemReviewPrompt.ADD_DOCUMENTATION, sourceFile);
            System.out.println(result);
            assertNotNull(result);
        } catch (IOException e) {
            e.printStackTrace();
            fail("Exception: " + e.getLocalizedMessage());
        } catch (InterruptedException e) {
            e.printStackTrace();
            fail("Exception: " + e.getLocalizedMessage());
        }
    }
}
