package leetcode.solutions.easy.twopointers;

/**
 * Time complexity: O(n)
 * Space complexity: O(1)
 * Intuition: if we find a mismatch, try skipping the left value and the right value.
 * If any of the two choices returns true, then return true, else return false.
 */

public class ValidPalindromeII {
    public boolean validPalindrome(String s) {
        int l = 0;
        int r = s.length() - 1;

        while (l < r) {
            if (s.charAt(l) != s.charAt(r)) {
                // Using r-- and l++ woud mutate local variables, leading to errors.
                // l + 1 and r - 1 adjust only the values passed to each call.
                return isPalindrome(s, l, r - 1) || isPalindrome(s, l + 1, r);
            }
            l++;
            r--;
        }
        return true;
    }

    private boolean isPalindrome(String s, int l, int r) {
        while (l < r) {
            if (s.charAt(l) != s.charAt(r)) return false;
            l++;
            r--;
        }
        return true;
    }
}

