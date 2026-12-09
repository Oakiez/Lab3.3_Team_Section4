import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class FizzBuzzTest {
    @Test
    void multipleOfThreeAndFiveReturnsFizzBuzz() {
        assertEquals("FizzBuzz", FizzBuzz.convert(15));
        assertEquals("FizzBuzz", FizzBuzz.convert(30));
        assertEquals("FizzBuzz", FizzBuzz.convert(90));
    }

    @Test
    void otherNumberReturnsItself() {
        assertEquals("1", FizzBuzz.convert(1));
    }
}