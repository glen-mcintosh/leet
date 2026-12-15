
// This times out
// static class Solution {
//     public int maxArea(int[] height) {

//       int max = 0;

//       for (int i = 0; i <= height.length-1; i++) {
//         for (int j = i + 1; j < height.length; j++){
          
//           int length = j - i;

//           int shortest = 0;

//           if (height[i] <= height[j]){
//             shortest = height[i];
//           } else {
//             shortest = height[j];
//           }
          
//           int volume = shortest * length;

//           if (volume > max){
//             max = volume;
//           } 
//         }
//       }

//       return max;
        
//     }
// }


static class Solution {
    public int maxArea(int[] height) {

      int max = 0;

      int left = 0;
      int right = height.length -1;

      while(true) {

        int length = right - left;

        if (left >= right) {
          return max;
        } else {

          int shortest = 0;

          if (height[left] <= height[right]) {
            shortest = height[left];
            left = left + 1;
          } else {
            shortest = height[right];
            right = right - 1;
          }
          
          int volume = shortest * length;

          if (volume > max) {
            max = volume;
          }

          continue;
        }
      }
    }
}

public static void main(String[] args) {
    Solution solution = new Solution();

    int[][] testCases = {
        {1, 8, 6, 2, 5, 4, 8, 3, 7},
        {1, 1},
        {4, 3, 2, 1, 4},
        {1, 2, 1},
        {1, 2, 3, 4, 5},
        {5, 4, 3, 2, 1},
        {0, 0},
        {0, 5, 0},
        {5, 0, 5},
        {3, 3, 3, 3},
        {1, 100, 100, 1},
        {2, 3, 10, 5, 7, 8, 9},
        {10, 1, 1, 1, 10},
        {1, 3, 2, 5, 2, 4},
        {10000, 10000}
    };

    int[] expected = {
        49,
        1,
        16,
        2,
        6,
        6,
        0,
        0,
        10,
        9,
        100,
        36,
        40,
        12,
        10000
    };

    for (int i = 0; i < testCases.length; i++) {
        try {
            int result = solution.maxArea(testCases[i]);

            System.out.printf(
                "%s | Input: %s | Expected: %d | Actual: %d%n",
                result == expected[i] ? "PASS" : "FAIL",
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
}