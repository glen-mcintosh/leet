
// // this doesnt work because each child only gets one cookie and we can not divvy up smaller portions  
// static class Solution {
//     public int findContentChildren(int[] g, int[] s) {

//       Arrays.sort(g); /// greed factors of each child, length of this is number of children 
//       Arrays.sort(s); /// number of cookies and how much they satisy the child greed
//       int cookieCount = 0;
//       int satisfiedChildrenCount = 0;

//       for (int i = 0; i < s.length; i++) {
//         cookieCount += s[i];
//       }

//       for (int i = 0; i < g.length; i++) {
//         if (cookieCount - g[i] >= 0 ) {
//           satisfiedChildrenCount++;
//           cookieCount -= g[i];
//         } else {
//           break;
//         }
//       }
//        return satisfiedChildrenCount; 
//     }
// }

// this only checks the same index in the neighboring array 
// static class Solution {
//     public int findContentChildren(int[] g, int[] s) {

//       int satisfiedChildrenCount = 0;
//       int shortestArrayLength = s.length > g.length ? g.length : s.length;

//       Arrays.sort(g);
//       Arrays.sort(s);

//       for (int i = 0; i < shortestArrayLength; i++){
//         if (s[i] >= g[i]){
//           satisfiedChildrenCount++;
//         } 
//       }
//       return satisfiedChildrenCount;
//     }
// }

static class Solution {
    public int findContentChildren(int[] g, int[] s) {

      int satisfiedChildrenCount = 0;

      Arrays.sort(g);
      Arrays.sort(s);
      int gLength = g.length;
      int sLength = s.length;

      int pointerS = 0;
      int pointerG = 0;

      while (pointerG < gLength && pointerS < sLength) {
        if (s[pointerS] >= g[pointerG]) {
          satisfiedChildrenCount++;
          pointerS++;
          pointerG++;
        } else {
          pointerS++;
        }
      }

      return satisfiedChildrenCount;  
    }
}


























public static void main(String[] args) {
    Solution solution = new Solution();

    int[][] g = {
        {1, 2, 3},      // 1
        {1, 2},         // 2
        {1, 2, 3},      // 3
        {3, 2, 1},      // 4
        {5, 6, 7},      // 5
        {1, 1, 1},      // 6
        {1},            // 7 
        {2, 3},         // 8
        {10, 9, 8, 7},  // 9
        {1, 2, 3, 4}    // 10
    };

    int[][] s = {
        {1, 1},        // 1
        {1, 2, 3},     // 2
        {},            // 3
        {1, 2, 3},     // 4
        {1, 2, 3},     // 5
        {1, 1},        // 6
        {1},           // 7
        {3},           // 8
        {5, 6, 7, 8},  // 9
        {4, 2, 1}      // 10
    };

    int[] expected = {1, 2, 0, 3, 0, 2, 1, 1, 2, 3};

    for (int i = 0; i < expected.length; i++) {
        int result = solution.findContentChildren(g[i], s[i]);

        System.out.printf(
            "Test %d: Expected: %d, Actual: %d — %s%n",
            i + 1,
            expected[i],
            result,
            result == expected[i] ? "PASS" : "FAIL"
        );
    }
}