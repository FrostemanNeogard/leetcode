package twoSum;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TwoSumTest {

    private TwoSum twoSum;

    @BeforeEach
    void setup() {
        twoSum = new TwoSum();
    }

    @Test
    void test() {
        int targetNum = 9;
        int[] input = {2, 7, 11, 15};
        List<Integer> output = Arrays.stream(this.twoSum.twoSum(input, targetNum)).boxed().toList();

        assertEquals(2, output.size());
        assertTrue(List.of(0, 1).contains(output.getFirst()));
    }

}
