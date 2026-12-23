import java.util.*;
// Description
// You are given a two-dimensional integer array intervals, where each intervals[i] = [start, end] represents the starting and ending times of a meeting.

// Determine the minimum number of conference rooms needed to accommodate every meeting without scheduling conflicts.

// A room can be reused immediately after its previous meeting ends.






static class Solution {
    public int minMeetingRooms(int[][] intervals) {
      
      Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
      PriorityQueue<Integer> roomEndTimes = new PriorityQueue<>();

      int neededRooms = 1;

      roomEndTimes.offer(intervals[0][1]);

      for (int i = 1; i < intervals.length; i++) {

        if (roomEndTimes.peek() > intervals[i][0]) {
          neededRooms++;
        } else {
          roomEndTimes.poll();
        }

        roomEndTimes.offer(intervals[i][1]);

      }

      return neededRooms;
    }
}






// static class Solution {
//     public int minMeetingRooms(int[][] intervals) {

//       Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

//       int numberOfRooms = 1;

//       int minStartTime = intervals[0][0];
//       int maxStartTime = intervals[0][1];

//       for (int i = 1; i < intervals.length; i++){
//         if (intervals[i][0] < maxStartTime) {
//           maxStartTime = intervals[i][1];
//           if (intervals[i][1] < minStartTime) {
//             minStartTime = intervals[i][1];
//             numberOfRooms++;
//           }
//         }
//       }
//       return numberOfRooms;
//     }
// }



public static void main(String[] args) {
    Solution solution = new Solution();

    int[][][] intervals = {
        // 1: Official example 1
        {{0, 30}, {5, 10}, {15, 20}},

        // 2: Official example 2
        {{7, 10}, {2, 4}},

        // 3: Single meeting
        {{1, 5}},

        // 4: Touching boundaries
        {{0, 5}, {5, 10}, {10, 15}},

        // 5: Unsorted, non-overlapping meetings
        {{10, 15}, {0, 3}, {5, 8}},

        // 6: Identical meetings
        {{1, 5}, {1, 5}, {1, 5}, {1, 5}},

        // 7: Same starting times
        {{1, 3}, {1, 5}, {1, 7}, {1, 9}},

        // 8: Same ending times
        {{1, 10}, {3, 10}, {5, 10}, {7, 10}},

        // 9: Nested meetings
        {{1, 20}, {2, 18}, {3, 16}, {4, 14}},

        // 10: Chain of overlapping meetings
        {{1, 4}, {3, 6}, {5, 8}, {7, 10}},

        // 11: Multiple overlapping meetings
        {{0, 5}, {1, 4}, {2, 3}, {3, 7}, {4, 6}, {5, 8}},

        // 12: Multiple simultaneous starts and ends
        {{0, 10}, {0, 10}, {10, 20}, {10, 20}, {10, 20}},

        // 13: Unsorted overlapping meetings
        {{20, 30}, {5, 15}, {10, 25}, {0, 10}, {15, 20}},

        // 14: One long meeting and several short meetings
        {{0, 100}, {1, 2}, {3, 4}, {5, 6}, {7, 8}},

        // 15: Two overlapping groups
        {{0, 10}, {1, 8}, {2, 9}, {20, 30}, {21, 29}},

        // 16: Maximum overlap occurs later
        {{0, 1}, {10, 50}, {12, 25}, {15, 20}, {18, 23}},

        // 17: Minimum and maximum allowed boundaries
        {{0, 1}, {999999, 1000000}},

        // 18: Long meeting with extreme boundaries
        {{0, 1000000}, {0, 1}, {999999, 1000000}},

        // 19: Complex unsorted overlap
        {{4, 9}, {2, 5}, {1, 7}, {6, 8}, {3, 10}},

        // 20: Completely overlapping meetings
        {{1, 100}, {2, 101}, {3, 102}, {4, 103}, {5, 104}},

        // 21: Large non-overlapping test
        new int[10000][2],

        // 22: Large overlapping test
        new int[10000][2]
    };

    // Generate large test cases
    for (int i = 0; i < 10000; i++) {
        intervals[20][i] = new int[]{i, i + 1};
        intervals[21][i] = new int[]{i, i + 10000};
    }

    int[] expected = {
        2, 1, 1, 1, 1,
        4, 4, 4, 4, 2,
        3, 3, 2, 2, 3,
        4, 1, 2, 4, 5,
        1, 10000
    };

    int passed = 0;

    for (int i = 0; i < expected.length; i++) {
        try {
            int result = solution.minMeetingRooms(intervals[i]);
            boolean success = result == expected[i];

            if (success) {
                passed++;
            }

            System.out.printf(
                "Test %02d: Expected: %5d, Actual: %5d — %s%n",
                i + 1,
                expected[i],
                result,
                success ? "PASS" : "FAIL"
            );

        } catch (Exception e) {
            System.out.printf(
                "Test %02d: ERROR — %s%n",
                i + 1,
                e.getMessage()
            );
        }
    }

    System.out.printf(
        "%nPassed %d/%d tests.%n",
        passed,
        expected.length
    );
}

