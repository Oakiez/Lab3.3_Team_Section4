package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

/**
 * Unit test for simple App.
 */
public class FizzBuzzTest {
    @Test
    void returnsNumberWhenNotMultiple() {
        assertEquals("1", new FizzBuzz().convert(1));
    }
}
