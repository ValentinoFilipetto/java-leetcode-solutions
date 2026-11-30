package leetcode.solutions.easy.twopointers;

/**
 * Pattern: Two Pointers
 * Time complexity: O(n)
 * Space complexity: O(1), as the array is modified in place.
 * Intuition: the first `r` elements are the portion of the array that can still be part of the result; anything after
 * that is irrelevant. When `nums[l]` equals `val`, replace it with the last element in that portion and decrease `r`.
 * Keep `l` in place so the replacement is checked too, since it may also equal `val`. Otherwise, advance `l`.
 * No swap is needed because elements at or beyond the returned length do not matter. `r` starts at `nums.length`
 * because it is the exclusive end (and length) of the portion being kept. Decreasing it for each removed value makes
 * it the correct return value; starting at `nums.length - 1` would leave out the last element.
 */

public class RemoveElement {
    public int removeElement(int[] nums, int val) {
        int l = 0;
        int r = nums.length;

        while (l < r) {
            if (nums[l] == val) {
                nums[l] = nums[r - 1];
                r--;
            } else l++;
        }
        return r;
    }
}
