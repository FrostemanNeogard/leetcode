package smallestNumberWithAllSetBits;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SmallestNumberWithAllSetBitsTest {

    private SmallestNumberWithAllSetBits smallest;

    @BeforeEach
    void setup() {
        this.smallest = new SmallestNumberWithAllSetBits();
    }

    @Test
    void testOne() {
        int input = 5;

        int expected = 7;
        int actual = this.smallest.smallestNumber(input);

        assertEquals(expected, actual);
    }

    @Test
    void testTwo() {
        int input = 10;

        int expected = 15;
        int actual = this.smallest.smallestNumber(input);

        assertEquals(expected, actual);
    }

    @Test
    void testThree() {
        int input = 3;

        int expected = 3;
        int actual = this.smallest.smallestNumber(input);

        assertEquals(expected, actual);
    }

}
