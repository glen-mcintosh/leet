import java.util.*;

static class Solution {
    public boolean containsDuplicate(int[] nums) {

        HashSet<Integer> hashSet = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {

            if (hashSet.contains(nums[i])){
              return true;
            } else {
              hashSet.add(nums[i]);
            }
        }

        return false;
    }
}


public static void main(String[] args) {
    Solution solution = new Solution();

    int[][] testCases = {
        {1, 2, 3, 1},
        {1, 2, 3, 4},
        {1, 1, 1, 3, 3, 4, 3, 2, 4, 2},
        {1},
        {1, 1},
        {1, 2},
        {0, 0},
        {-1, -2, -3, -1},
        {-1, -2, -3, -4},
        {5, 5, 5, 5, 5},
        {1, 2, 3, 4, 5, 6, 7, 8, 9},
        {1, 2, 3, 4, 5, 6, 7, 8, 1},
        {0, -1, 1, -2, 2},
        {1000000000, -1000000000},
        {1000000000, -1000000000, 1000000000},
        {3, 2, 1, 2}
    };

    boolean[] expected = {
        true,
        false,
        true,
        false,
        true,
        false,
        true,
        true,
        false,
        true,
        false,
        true,
        false,
        false,
        true,
        true
    };

    int passed = 0;

    for (int i = 0; i < testCases.length; i++) {
        try {
            boolean result = solution.containsDuplicate(testCases[i]);

            boolean correct = result == expected[i];

            if (correct) {
                passed++;
            }

            System.out.printf(
                "%s | Input: %s | Expected: %b | Actual: %b%n",
                correct ? "PASS" : "FAIL",
                java.util.Arrays.toString(testCases[i]),
                expected[i],
                result
            );

        } catch (Exception e) {
            System.out.printf(
                "ERROR | Input: %s | %s%n",
                java.util.Arrays.toString(testCases[i]),
                e.getMessage()
            );
        }
    }

    System.out.printf(
        "%nPassed %d/%d test cases.%n",
        passed,
        testCases.length
    );
}