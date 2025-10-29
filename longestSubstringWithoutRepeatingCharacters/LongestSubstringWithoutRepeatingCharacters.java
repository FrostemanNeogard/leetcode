package longestSubstringWithoutRepeatingCharacters;

public class LongestSubstringWithoutRepeatingCharacters {
    public int lengthOfLongestSubstring(String input) {

        int max = 0;
        StringBuilder current;

        for (int i = 0; i < input.length(); i++) {
            int currentSubstringLength = 1;
            current = new StringBuilder(String.valueOf(input.charAt(i)));

            for (int x = i + 1; x < input.length(); x++) {
                if (current.toString().contains(String.valueOf(input.charAt(x)))) {
                    break;
                }

                current.append(input.charAt(x));
                currentSubstringLength++;
            }

            if (currentSubstringLength > max) {
                max = currentSubstringLength;
            }
        }

        return max;

    }
}
