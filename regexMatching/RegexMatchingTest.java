package regexMatching;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RegexMatchingTest {

    private RegexMatching regexMatching;

    @BeforeEach
    void setup() {
        this.regexMatching = new RegexMatching();
    }

    @Test
    void testOne() {
        String inputString = "aa";
        String inputPattern = "a";

        boolean expected = false;

        boolean actual = this.regexMatching.isMatch(inputString, inputPattern);

        assertEquals(expected, actual);
    }

    @Test
    void testTwo() {
        String inputString = "aa";
        String inputPattern = "a*";

        boolean expected = true;

        boolean actual = this.regexMatching.isMatch(inputString, inputPattern);

        assertEquals(expected, actual);
    }

    @Test
    void testThree() {
        String inputString = "ab";
        String inputPattern = ".*";

        boolean expected = true;

        boolean actual = this.regexMatching.isMatch(inputString, inputPattern);

        assertEquals(expected, actual);
    }

}
