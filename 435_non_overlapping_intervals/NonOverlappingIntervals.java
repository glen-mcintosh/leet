import java.util.*;


/// this wasnt going where i wanted 
// static class Solution {
//     public int eraseOverlapIntervals(int[][] intervals) {

//       Arrays.sort(intervals, Comparator.comparingInt((int[] row) -> row[0]).thenComparingInt(row -> row[1]));

//       int count = 0;
//       int intervalsToRemove = 0;


//       HashMap<Integer, Integer> hashMap = new HashMap<>();
      
//       while (count < intervals.length) {
//         if (hashMap.containsKey(intervals[count][0])){
//           intervalsToRemove++;
//         } else {

//           for (int i = intervals[count][1] -1; i >= 0; i--) {
//             if (hashMap.containsValue(intervals[i][1])) {
//               intervalsToRemove++;
//             } else {
//               hashMap.put(intervals[count][0], intervals[count][1]);
//               break;
//             }
//           }
//         }
//         count++;
//       }
//       return intervalsToRemove;
//     }
// }


static class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
      Arrays.sort(intervals, Comparator.comparingInt((int[] row) -> row[1]));

      int intervalsToRemove = 0;
      int previousEnd = intervals[0][1];

      for (int i = 1; i < intervals.length; i++) {
        if (intervals[i][0] >= previousEnd) {
          previousEnd = intervals[i][1];
          continue;
        } else {
          intervalsToRemove++;
        }
      }

      return intervalsToRemove;
    }
}













public static void main(String[] args) {
    Solution solution = new Solution();

    int[][][] intervals = {
        {{1, 2}, {2, 3}, {3, 4}, {1, 3}},
        {{1, 2}, {1, 2}, {1, 2}},
        {{1, 2}, {2, 3}},
        {{1, 2}},
        {{1, 10}, {2, 3}, {3, 4}, {4, 5}},
        {{1, 4}, {2, 5}, {3, 6}},
        {{5, 7}, {1, 3}, {3, 5}, {2, 6}},
        {{-5, -3}, {-4, -2}, {-2, 0}, {0, 2}},
        {{1, 100}, {11, 22}, {1, 11}, {2, 12}},
        {{1, 2}, {3, 4}, {5, 6}}
    };

    int[] expected = {
        1, 2, 0, 0, 1, 2, 1, 1, 2, 0
    };

    for (int i = 0; i < expected.length; i++) {
        int result = solution.eraseOverlapIntervals(intervals[i]);

        System.out.printf(
            "Test %d: Expected: %d, Actual: %d — %s%n",
            i + 1,
            expected[i],
            result,
            result == expected[i] ? "PASS" : "FAIL"
        );
    }
}