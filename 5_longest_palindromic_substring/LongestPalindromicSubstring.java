import java.util.*;



// start in the middle. Two pointer and walk outward I think. I think there should be two solutions for 
// even and odd length numbers. 
static class Solution {
    public String longestPalindrome(String s) {

        String longestSubstring = s.substring(0, 1);

        boolean isEven = s.length() % 2 == 0;

        for (int i = 0; i < s.length(); i++) {

            for (int offset = 0; offset <= 1; offset++) {

                int left = i;
                int right = i + offset;
                  while ( right < s.length() && left >= 0 ) {

                      if (s.charAt(left) == s.charAt(right)) {

                          if (right - left +1  > longestSubstring.length()) {
                              longestSubstring = s.substring(left, right+1);
                          }
                          
                          left--;
                          right++;

                      } else { 
                        break;
                      } 
                  }
            }
        }
        return longestSubstring;
    }
}

// 0 1 2 3 4 5 6 7 8 9







public static void main(String[] args) {
    Solution solution = new Solution();

    String[] testCases = {
        "babad",
        "cbbd",
        "a",
        "ac",
        "aa",
        "aba",
        "abba",
        "abc",
        "aaaaa",
        "racecar",
        "bananas",
        "forgeeksskeegfor",
        "abacdfgdcaba",
        "abcba",
        "aacabdkacaa",
        "abaxyzzyxf",
        "abcdefgfedcba",
        "aabbaa",
        "abcddcbaxyz",
        "1234321"
    };

    String[][] expected = {
        {"bab", "aba"},
        {"bb"},
        {"a"},
        {"a", "c"},
        {"aa"},
        {"aba"},
        {"abba"},
        {"a", "b", "c"},
        {"aaaaa"},
        {"racecar"},
        {"anana"},
        {"geeksskeeg"},
        {"aba"},
        {"abcba"},
        {"aca"},
        {"xyzzyx"},
        {"abcdefgfedcba"},
        {"aabbaa"},
        {"abcddcba"},
        {"1234321"}
    };

    int passed = 0;

    for (int i = 0; i < testCases.length; i++) {
        try {
            String result = solution.longestPalindrome(testCases[i]);

            boolean correct = java.util.Arrays
                .asList(expected[i]).contains(result);

            if (correct) {
                passed++;
            }

            System.out.printf(
                "%s | Input: \"%s\" | Expected: %s | Actual: \"%s\"%n",
                correct ? "PASS" : "FAIL",
                testCases[i],
                java.util.Arrays.toString(expected[i]),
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

    System.out.printf(
        "%nPassed %d/%d test cases.%n",
        passed,
        testCases.length
    );
}