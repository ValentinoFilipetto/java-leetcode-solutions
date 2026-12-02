package leetcode.solutions.easy.various;

/**
 * Pattern: Boyer-Moore Voting Algorithm
 * Time complexity: O(n)
 * Space complexity: O(1)
 * Intuition:  The majority element (appearing > n/2 times) will always "survive" a cancellation battle against all other elements combined.
 * Think of it like a vote war:
 * - Every element "votes" for itself
 * - When two different elements meet, they cancel each other out
 */

public class MajorityElement {
    public int majorityElement(int[] nums) {
        int count = 0;
        int currentMajorityElement = nums[0];

        for (int num : nums) {
            if (num == currentMajorityElement) count++;
            if (num != currentMajorityElement) count--;
            if (count == 0) {
                currentMajorityElement = num;
                count++;
            }
        }
        return currentMajorityElement;
    }
}
