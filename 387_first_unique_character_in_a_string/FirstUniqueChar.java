import java.util.*;

// static class Solution {
//     public int firstUniqChar(String s) {

//       if (s.length() == 1){
//         return 0;
//       }
      
//         for (int i = 0; i <= s.length() -1; i++) {
//             boolean isUnique = true;
            
//             for (int j = s.length() - 1; j >= 0; j--) {

//                 // System.out.printf("Comparing left index %d: %c to right index %d: %c", i, s.charAt(i), j, s.charAt(j));
//                 // System.out.println();
//                 if (s.charAt(i) == s.charAt(j)) {

//                     if (i != j){
//                         isUnique = false;
//                     }
                    
//                     continue;
//                 }
//             }
//             if (isUnique){
//               return i;
//             }
//         }
//         return -1;
//     }
// }

static class Solution {
    public int firstUniqChar(String s) {

        HashMap<Character, Integer> hashMap = new HashMap<>();

        if (s.length() == 1){
          return 0;
        }

        for (int i = s.length() - 1; i >= 0; i--) {

            char current = s.charAt(i);

            if (!hashMap.containsKey(current)) {
                hashMap.put(current, 1);
            } else {
                hashMap.put(current, hashMap.get(current) + 1);
            }
        }

        // for (char i: hashMap.keySet()){
        //     System.out.println("key: " + i + " value: " + hashMap.get(i));
        // }

        for (int i = 0; i <= s.length() - 1; i ++) {
            if (hashMap.get(s.charAt(i)) == 1) {
                return i;
            }
        }

        return -1;
    }
}



public static void main(String[] args) {
    Solution solution = new Solution();

    String[] testCases = {
        "leetcode",
        "loveleetcode",
        "aabb",
        "a",
        "aa",
        "ab",
        "abcabc",
        "aabbc",
        "aabbcddee",
        "zabcdefghijklmnopqrstuvwxyz",
        "dddccdbba",
        "ababababx",
        "aabbccddee",
        "swiss",
        "racecar",
        "abcdefghijklmnopqrstuvwxyz"
    };

    int[] expected = {
        0,
        2,
        -1,
        0,
        -1,
        0,
        -1,
        4,
        4,
        1,
        8,
        8,
        -1,
        1,
        3,
        0
    };

    for (int i = 0; i < testCases.length; i++) {
        try {
            int result = solution.firstUniqChar(testCases[i]);

            System.out.printf(
                "%s | Input: \"%s\" | Expected: %d | Actual: %d%n",
                result == expected[i] ? "PASS" : "FAIL",
                testCases[i],
                expected[i],
                result
            );

        } catch (Exception e) {
            System.out.printf(
                "ERROR | Input: \"%s\" | %s%n",
                testCases[i],
                e.getMessage()
            );
        }
    }
}