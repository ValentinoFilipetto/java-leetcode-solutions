package leetcode.solutions.medium.sorting;

/**
 * Pattern: Counting Sort
 * Time complexity: O(n)
 * Space complexity: O(1)
 */

public class SortColors {
    public void sortColors(int[] nums) {
        int[] count = new int[3];

        for (int num : nums) count[num]++;

        int i = 0;
        for (int j = 0; j < nums.length; j++) {
            while (count[i] == 0) i++;
            nums[j] = i;
            count[i]--;
        }
    }
}
