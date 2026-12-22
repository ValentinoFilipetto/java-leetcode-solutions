package leetcode.solutions.easy.twopointers;

/**
 * Pattern: Two Pointers
 * Time complexity: O(m + n)
 * Space complexity: O(m + n)
 */

public class MergeStringAlternately {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder res = new StringBuilder();
        int p1 = 0;
        int p2 = 0;

        while (p1 < word1.length() && p2 < word2.length()) {
            res.append(word1.charAt(p1++));
            res.append(word2.charAt(p2++));
        }

        while (p1 < word1.length()) res.append(word1.charAt(p1++));
        while (p2 < word2.length()) res.append(word2.charAt(p2++));

        return res.toString();
    }
}
