static class Solution {
    public int findMinArrowShots(int[][] points) {

      Arrays.sort(points, (a, b) -> Integer.compare(a[1], b[1]));

      int arrowsNeeded = 1;
      int balloonRight = points[0][1];

      for (int i = 1; i < points.length; i++) {
        if (points[i][0] > balloonRight) {
          balloonRight = points[i][1];
          arrowsNeeded++;
        } 
      }

      return arrowsNeeded;
    }
}

















public static void main(String[] args) {
    Solution solution = new Solution();

    int[][][] points = {
        {{10, 16}, {2, 8}, {1, 6}, {7, 12}},
        {{1, 2}, {3, 4}, {5, 6}, {7, 8}},
        {{1, 2}, {2, 3}, {3, 4}, {4, 5}},
        {{1, 5}},
        {{1, 5}, {1, 5}, {1, 5}},
        {{1, 10}, {2, 8}, {3, 6}},
        {{-10, -5}, {-6, -2}, {-1, 3}, {3, 5}},
        {{7, 10}, {1, 3}, {2, 6}, {5, 8}},
        {{1, 10}, {2, 3}, {4, 5}, {6, 7}},
        {{Integer.MIN_VALUE, Integer.MIN_VALUE + 1},
         {Integer.MAX_VALUE - 1, Integer.MAX_VALUE}}
    };

    int[] expected = {
        2, 4, 2, 1, 1, 1, 2, 2, 3, 2
    };

    for (int i = 0; i < expected.length; i++) {
        int result = solution.findMinArrowShots(points[i]);

        System.out.printf(
            "Test %d: Expected: %d, Actual: %d — %s%n",
            i + 1,
            expected[i],
            result,
            result == expected[i] ? "PASS" : "FAIL"
        );
    }
}