package leetcode.solutions.easy.twopointers;

import java.util.function.Predicate;

/**
 * Pattern: Two Pointers
 * Time complexity: O(n)
 * Space complexity: O(1)
 */

public class ValidPalindrome {
    public boolean isPalindrome(String s) {
        int l = 0;
        int r = s.length() - 1;

        while (l < r) {
            while (l < r && !isAlphanumeric.test((s.charAt(l)))) l++;
            while (r > l && !isAlphanumeric.test((s.charAt(r)))) r--;

            if (Character.toLowerCase(s.charAt(l)) != Character.toLowerCase(s.charAt(r))) return false;
            l++;
            r--;
        }
        return true;
    }

    private Predicate<Character> isAlphanumeric = c -> Character.isLetterOrDigit(c);
}
