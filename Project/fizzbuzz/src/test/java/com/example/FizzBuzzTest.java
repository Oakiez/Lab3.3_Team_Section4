package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class FizzBuzzTest {


    @Test
    public void testNormalNumber() {
        FizzBuzz fb = new FizzBuzz();
        assertEquals("1", fb.convert(1));
    }

    @Test
    public void testBuzz() {
        FizzBuzz fb = new FizzBuzz();
        assertEquals("Buzz", fb.convert(5));
        assertEquals("Buzz", fb.convert(10));
    }

} // <-- ปีกกาปิดท้ายไฟล์
