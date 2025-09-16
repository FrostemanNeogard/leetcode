package twoSum;

import java.util.stream.IntStream;

public class TwoSum {
    public int[] twoSum(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            int currentNumOne = nums[i];

            for (int x = 0; x < nums.length; x++) {
                int currentNumTwo = nums[x];

                if (i == x) {
                    continue;
                }

                if (currentNumOne + currentNumTwo == target) {
                    return IntStream.of(i, x).toArray();
                }
            }
        }

        return new int[2];
    }
}
