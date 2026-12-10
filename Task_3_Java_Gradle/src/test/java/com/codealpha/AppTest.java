
package com.codealpha;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AppTest {

    @Test
    void testGetMessage() {

        String expected = "Hello from CodeAlpha Java Gradle Project!";

        String actual = App.getMessage();

        assertEquals(expected, actual);
    }
}
