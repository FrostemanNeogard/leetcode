package palindromeNumber;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PalindromeNumberTest {

    private PalindromeNumber palindromeNumber;

    @BeforeEach
    void setup() {
        this.palindromeNumber = new PalindromeNumber();
    }

    @Test
    void testTrue() {
        int input = 12;

        boolean result = this.palindromeNumber.isPalindrome(input);

        assertFalse(result);
    }

    @Test
    void testFalse() {
        int input = 11;

        boolean result = this.palindromeNumber.isPalindrome(input);

        assertTrue(result);
    }

}
