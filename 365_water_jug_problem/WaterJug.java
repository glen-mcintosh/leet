static class Solution {
    public boolean canMeasureWater(int x, int y, int target) {

        if ((x! * y!) % target == 0){
          return true;
        } 

        return false;
    }
}




public static void main(String[] args) {
    Solution solution = new Solution();

    int[][] testCases = {
        {3, 5, 4},
        {2, 6, 5},
        {1, 2, 3},
        {1, 1, 1},
        {1, 1, 2},
        {1, 1, 3},
        {3, 5, 8},
        {3, 5, 9},
        {5, 5, 5},
        {5, 5, 3},
        {4, 6, 2},
        {4, 6, 5},
        {7, 11, 6},
        {6, 10, 8},
        {6, 10, 7},
        {2, 3, 1},
        {8, 12, 4},
        {8, 12, 16},
        {999, 1000, 1},
        {1000, 2000, 1500}
    };

    boolean[] expected = {
        true,
        false,
        true,
        true,
        true,
        false,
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
        true,
        true,
        true,
        false
    };

    int passed = 0;

    for (int i = 0; i < testCases.length; i++) {
        int x = testCases[i][0];
        int y = testCases[i][1];
        int target = testCases[i][2];

        try {
            boolean result = solution.canMeasureWater(x, y, target);

            boolean correct = result == expected[i];

            if (correct) {
                passed++;
            }

            System.out.printf(
                "%s | Jug 1: %d | Jug 2: %d | Target: %d | Expected: %b | Actual: %b%n",
                correct ? "PASS" : "FAIL",
                x,
                y,
                target,
                expected[i],
                result
            );

        } catch (Exception e) {
            System.out.printf(
                "ERROR | Jug 1: %d | Jug 2: %d | Target: %d | %s%n",
                x,
                y,
                target,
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