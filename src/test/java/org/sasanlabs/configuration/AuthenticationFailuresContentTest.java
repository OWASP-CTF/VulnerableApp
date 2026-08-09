package org.sasanlabs.configuration;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

class AuthenticationFailuresContentTest {

    private static final String A07_2025_URL =
            "https://owasp.org/Top10/2025/A07_2025-Authentication_Failures/";

    @Test
    void authenticationGuidanceReferencesOwaspTop10_2025() throws IOException {
        String messages = readResource("/i18n/messages.properties");

        assertTrue(messages.contains("A07:2025 \\u2013 Authentication Failures"));
        assertTrue(messages.contains(A07_2025_URL));
        assertFalse(messages.contains("A07_2021-Identification_and_Authentication_Failures"));
    }

    private String readResource(String path) throws IOException {
        try (InputStream input = getClass().getResourceAsStream(path)) {
            if (input == null) {
                throw new IOException("Missing classpath resource: " + path);
            }
            return new String(input.readAllBytes(), StandardCharsets.UTF_8);
        }
    }
}
