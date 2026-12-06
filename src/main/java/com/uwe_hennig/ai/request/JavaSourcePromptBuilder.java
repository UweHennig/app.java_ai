/// @(#)JavaSourcePromptBuilder.java
/// Copyright (c) 2026 Uwe Hennig
/// All rights reserved.
package com.uwe_hennig.ai.request;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/// JavaSourcePromptBuilder
///
/// @author Uwe Hennig
public class JavaSourcePromptBuilder {
    // numCtx 2.7 =  8192 * 2.7 ~ 22_000
    private static final int     MAX_CHARS            = 22_000;
    private static final Pattern STRINGS_AND_COMMENTS = Pattern.compile("(\"(?:\\\\.|[^\"\\\\])*\")|(/\\*.*?\\*/)|(//[^\\r\\n]*)", Pattern.DOTALL);
    private static final Pattern EMPTY_LINES          = Pattern.compile("(?m)^\\s*$\\R");

    private JavaSourcePromptBuilder() {
    }

    public static String fromFile(Path javaFile) throws IOException {
        if (!Files.isRegularFile(javaFile)) {
            throw new IllegalArgumentException("File not found: " + javaFile);
        }

        String rawCode = Files.readString(javaFile, StandardCharsets.UTF_8);
        String compactCode = minifyJavaCode(rawCode);

        if (compactCode.isBlank()) {
            throw new IllegalArgumentException("The file does not contain any code: " + javaFile);
        }
        if (compactCode.length() > MAX_CHARS) {
            throw new IllegalArgumentException("Compressed code is still too large (" + compactCode.length() + " character, Max: " + MAX_CHARS + ")");
        }

        return """
            Analyse the following Java class (%s):

            ```java
            %s
            ```
            """.formatted(javaFile.getFileName(), compactCode);
    }

    /// Removes block and line comments (whilst preserving string literals) as well as blank lines.
    public static String minifyJavaCode(String source) {
        Matcher matcher = STRINGS_AND_COMMENTS.matcher(source);
        StringBuilder sb = new StringBuilder();

        while (matcher.find()) {
            if (matcher.group(1) != null) {
                matcher.appendReplacement(sb, Matcher.quoteReplacement(matcher.group(1)));
            } else {
                matcher.appendReplacement(sb, "");
            }
        }
        matcher.appendTail(sb);

        return EMPTY_LINES.matcher(sb.toString()).replaceAll("").strip();
    }
}
