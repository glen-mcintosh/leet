static class Solution {
    public int search(int[] nums, int target) {
        int right = nums.length - 1; 
        int left = 0;

        while (left <= right) {

            int middle = (left + right) / 2;
            if (nums[middle] < target) {

              left = middle + 1;

              continue;
                
            } else if (nums[middle] > target){

              right = middle - 1; 

              continue;
              
            } else {
              return middle; 
            }
        }
        return -1; 
    }
}


public static void main(String[] args) {
    Solution solution = new Solution();

    int[][] testCases = {
        {-1, 0, 3, 5, 9, 12},
        {-1, 0, 3, 5, 9, 12},
        {5},
        {5},
        {1, 2},
        {1, 2},
        {1, 2, 3, 4, 5},
        {1, 2, 3, 4, 5},
        {1, 2, 3, 4, 5},
        {1, 2, 3, 4, 5},
        {-10, -8, -6, -4, -2},
        {-10, -8, -6, -4, -2},
        {2, 4, 6, 8, 10, 12},
        {2, 4, 6, 8, 10, 12},
        {1, 3, 5, 7, 9, 11, 13},
        {-100, -50, 0, 50, 100}
    };

    int[] targets = {
        9,
        2,
        5,
        -5,
        1,
        2,
        1,
        5,
        3,
        6,
        -6,
        -7,
        8,
        7,
        11,
        0
    };

    int[] expected = {
        4,
        -1,
        0,
        -1,
        0,
        1,
        0,
        4,
        2,
        -1,
        2,
        -1,
        3,
        -1,
        5,
        2
    };

    int passed = 0;

    for (int i = 0; i < testCases.length; i++) {
        try {
            int result = solution.search(testCases[i], targets[i]);

            boolean correct = result == expected[i];

            if (correct) {
                passed++;
            }

            System.out.printf(
                "%s | Input: %s | Target: %d | Expected: %d | Actual: %d%n",
                correct ? "PASS" : "FAIL",
                java.util.Arrays.toString(testCases[i]),
                targets[i],
                expected[i],
                result
            );

        } catch (Exception e) {
            System.out.printf(
                "ERROR | Input: %s | Target: %d | %s%n",
                java.util.Arrays.toString(testCases[i]),
                targets[i],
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