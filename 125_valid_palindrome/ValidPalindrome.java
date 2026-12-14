



// static class Solution {
//     public boolean isPalindrome(String s) {


//         String trimmed = s.replaceAll("\\p{Punct}", "").toLowerCase().replaceAll("\\s+", "");

//         int left = 0;
//         int right = 0;
//         if (trimmed.length() == 0 || trimmed.length() == 1) {
//             return true;
//         } else {
//             right = trimmed.length() -1;
//         }

//         System.out.println(trimmed);
        
//         while (true) {

//             System.out.printf(
//                 "Left [%d]: '%c' | Right [%d]: '%c'%n",
//                 left, trimmed.charAt(left),
//                 right, trimmed.charAt(right)
//             );
//             if (trimmed.charAt(left) == trimmed.charAt(right)) {
//                 if (left >= right) {
//                     return true;
//                 }
//                 left ++;
//                 right --;
//                 continue;
//             } else {
//                 return false;
//             }
//         }
//     }
// }

static class Solution {
    public boolean isPalindrome(String s) {

        String trimmed = s.replaceAll("\\p{Punct}", "").toLowerCase().replaceAll("\\s+", "");

        String reversed = "";

        if (trimmed.length() == 0 || trimmed.length() == 1) {
            return true;
        } else {
          for (int i = trimmed.length() - 1; i >= 0; i--) {
              reversed = reversed + trimmed.charAt(i);
          }

          return (trimmed.equals(reversed));
        }
    }
}









public static void main(String[] args) {
    Solution solution = new Solution();

    String[] testCases = {
        "A man, a plan, a canal: Panama",
        "race a car",
        " ",
        "",
        "a",
        "aa",
        "ab",
        "aba",
        "abba",
        "abcba",
        "abca",
        "Aba",
        "0P",
        ".,",
        "12321",
        "12345",
        "No lemon, no melon",
        "Was it a car or a cat I saw?"
    };

    boolean[] expected = {
        true,
        false,
        true,
        true,
        true,
        true,
        false,
        true,
        true,
        true,
        false,
        true,
        false,
        true,
        true,
        false,
        true,
        true
    };

    for (int i = 0; i < testCases.length; i++) {
        try {
            boolean result = solution.isPalindrome(testCases[i]);

            System.out.printf(
                "%s | Input: \"%s\" | Expected: %b | Actual: %b%n",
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