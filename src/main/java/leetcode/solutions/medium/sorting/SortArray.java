package leetcode.solutions.medium.sorting;

import java.util.ArrayList;

/**
 * Pattern: Merge Sort
 * Time complexity: O(n log n)
 * Space complexity:
 * Intuition:
 * - Merge Sort is a Divide & Conquer type of algorithm, in that we first divide the input into subinputs
 *   and we achieve a successful state there (in this specific case, the subinputs get sorted, in place, in increasing order).
 *   Subsequently, we merge the subinputs together to achieve a complete solution.
 * - It takes O(n log n) because we halve the search space at each invocation of mergeSort()
 */

public class SortArray {
    public int[] sortArray(int[] nums) {
        mergeSort(nums, 0, nums.length - 1);
        return nums;
    }

    private void mergeSort(int[] arr, int l, int r) {
        if (l >= r) return;

        int m = (l + r) / 2;
        mergeSort(arr, l, m);
        mergeSort(arr, m + 1, r);
        merge(arr, l, m, r);
    }

    private void merge(int[] arr, int l, int m, int r) {
        ArrayList<Integer> temp = new ArrayList<>();
        int i = l;
        int j = m + 1;
        
        // Here's where the actual merge takes place.
        while (i <= m && j <= r) {
            if (arr[i] <= arr[j]) temp.add(arr[i++]);
            else temp.add(arr[j++]);
        }

        // This is needed to take care of potential leftover elements in the first half.
        while (i <= m) temp.add(arr[i++]);
        // This is needed to take care of potential leftover elements in the second half.
        while (j <= r) temp.add(arr[j++]);

        // Here we copy values back into the original array.
        for (i = l; i <= r; i++) arr[i] = temp.get(i - l);
    }
}
