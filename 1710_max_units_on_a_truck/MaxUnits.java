import java.util.*;


static class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {

      int loadSize = 0;
      int boxCount = 0;

      

      Arrays.sort(boxTypes, (a, b) -> Integer.compare(b[1], a[1]));

      for (int i = 0; i < boxTypes.length; i++){

        int availableBoxes = truckSize - boxCount;
        int boxNum = Math.min(availableBoxes, boxTypes[i][0]); 
        loadSize += boxNum * boxTypes[i][1];
        boxCount += boxNum;

        if (boxCount == truckSize) {
            break;
        }
      }
      return loadSize; 
    }
}




      // for (int i : boxMap.keySet()) {
      //   System.out.println("key: " + i + " value: " + boxMap.get(i));
      // }



      // for (int i = 0; i < boxTypes.length; i++) {
      //   boxMap.put(boxTypes[i][1], boxTypes[i][0]);
      // }

      // for (int i : boxMap.keySet()) {
      //   System.out.println("key: " + i + " value: " + boxMap.get(i));
      // }


      // for (Map.Entry<Integer, Integer> e : boxMap.entrySet()) {

      //   for (int i = 0; i < e.getValue(); i++) {
      //     if (boxCount < truckSize ){
      //       loadSize += e.getKey();
      //       boxCount++;
      //     }
      //   }
      // }

















public static void main(String[] args) {
    Solution solution = new Solution();

    int[][][] boxTypes = {
        {{1, 3}, {2, 2}, {3, 1}},
        {{5, 10}, {2, 5}, {4, 7}, {3, 9}},
        {{3, 4}},
        {{3, 4}},
        {{2, 1}, {1, 10}, {3, 5}},
        {{3, 2}, {4, 2}, {1, 2}},
        {{2, 9}, {4, 3}},
        {{2, 3}, {1, 7}},
        {{5, 2}, {4, 3}, {2, 10}},
        {{1, 1}}
    };

    int[] truckSize = {
        4, 10, 2, 10, 3, 5, 1, 3, 6, 1
    };

    int[] expected = {
        8, 91, 8, 12, 20, 10, 9, 13, 32, 1
    };

    for (int i = 0; i < expected.length; i++) {
        int result = solution.maximumUnits(boxTypes[i], truckSize[i]);

        System.out.printf(
            "Test %d: Expected: %d, Actual: %d — %s%n",
            i + 1,
            expected[i],
            result,
            result == expected[i] ? "PASS" : "FAIL"
        );
    }
}