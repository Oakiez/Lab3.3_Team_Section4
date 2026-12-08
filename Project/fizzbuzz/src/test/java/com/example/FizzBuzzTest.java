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

    @Test
    void returnsFizzWhenMultipleOf3() {
        FizzBuzz fb = new FizzBuzz();
        assertEquals("Fizz", fb.convert(3));
        assertEquals("Fizz", fb.convert(99));
    }
}
