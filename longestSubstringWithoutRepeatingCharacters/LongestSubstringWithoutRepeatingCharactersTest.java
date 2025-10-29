package longestSubstringWithoutRepeatingCharacters;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LongestSubstringWithoutRepeatingCharactersTest {

    private LongestSubstringWithoutRepeatingCharacters longest;

    @BeforeEach
    void setup() {
        this.longest = new LongestSubstringWithoutRepeatingCharacters();
    }

    @Test
    void test() {
        String input = "abcabcbb";

        int expected = 3;

        int actual = this.longest.lengthOfLongestSubstring(input);

        assertEquals(expected, actual);
    }

    @Test
    void testTwo() {
        String input = "bbbbb";

        int expected = 1;

        int actual = this.longest.lengthOfLongestSubstring(input);

        assertEquals(expected, actual);
    }


    @Test
    void testThree() {
        String input = "pwwkew";

        int expected = 3;

        int actual = this.longest.lengthOfLongestSubstring(input);

        assertEquals(expected, actual);
    }


}
