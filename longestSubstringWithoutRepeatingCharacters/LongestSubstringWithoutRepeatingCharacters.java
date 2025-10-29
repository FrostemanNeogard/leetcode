package longestSubstringWithoutRepeatingCharacters;

public class LongestSubstringWithoutRepeatingCharacters {
    public int lengthOfLongestSubstring(String s) {

        int max = 0;
        StringBuilder current;

        for (int i = 0; i < s.length(); i++) {
            int currentSubstringLength = 1;
            current = new StringBuilder(String.valueOf(s.charAt(i)));

            for (int x = i + 1; x < s.length(); x++) {
                if (current.toString().contains(String.valueOf(s.charAt(x)))) {
                    break;
                }

                current.append(s.charAt(x));
                currentSubstringLength++;
            }

            if (currentSubstringLength > max) {
                max = currentSubstringLength;
            }
        }

        return max;

    }
}
