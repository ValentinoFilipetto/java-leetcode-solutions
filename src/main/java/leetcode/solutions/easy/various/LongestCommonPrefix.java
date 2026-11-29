package leetcode.solutions.easy.various;

/**
 * Pattern: Vertical Scanning (Iteration)
 * Time complexity: O(n * m), where n is the number of strings and m is the average length of these strings.
 * Space complexity: O(1), since we did not use extra space.
 * Intuition: compare character at index i for each string.
 * As soon as a mismatch is found, return prefix found so far.
 */

public class LongestCommonPrefix {
    public String longestCommonPrefix(String[] strs) {
        StringBuilder res = new StringBuilder();

        for (int i = 0; i < strs[0].length(); i++) {
            char c = strs[0].charAt(i);        

            for (int j = 1; j < strs.length; j++) {
                String curr = strs[j];
                if (i >= curr.length() || curr.charAt(i) != c) return res.toString();
            }

            res.append(c);
        }
        return res.toString();
    }
}
