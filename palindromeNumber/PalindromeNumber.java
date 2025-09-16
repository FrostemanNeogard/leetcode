package palindromeNumber;

public class PalindromeNumber {

    public boolean isPalindrome(int x) {
        String stringX = String.valueOf(x);
        StringBuilder reversedX = new StringBuilder(String.valueOf(x)).reverse();
        return stringX.contentEquals(reversedX);
    }

}
