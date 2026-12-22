package leetcode.solutions.medium.hashing;

import java.util.HashSet;
import java.util.Set;

/**
 * Pattern: Hashing
 * Time complexity: O(n)
 * Space complexity: O(n)
 * 
 * Note: the reason why we loop over `seen` instead of `nums` is that we may have
 * cases like this: nums = [1, 1, 1, ..., 1, 2, 3, ..., 50000]
 * where the start of a long run appears many times, so the full run gets walked once for every copy.
 * This gets us to O(n^2) and yields TLE on LeetCode.
 */

class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> seen = new HashSet<>();

        for (int num : nums) seen.add(num);

        int maxSoFar = 0;
        for (int num : seen) {
            int length = 1;

            if (seen.contains(num - 1)) continue;

            while (seen.contains(++num)) length++;

            maxSoFar = Math.max(maxSoFar, length);
        }
        return maxSoFar;
    }
}
