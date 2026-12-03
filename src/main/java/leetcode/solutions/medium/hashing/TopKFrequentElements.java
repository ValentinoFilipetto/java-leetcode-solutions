package leetcode.solutions.medium.hashing;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Pattern: Hashing, Bucket Sort
 * Time complexity: O(n)
 * Space complexity: O(n)
 * Note: there is a solution based on a size-k min-heap which may be more intuitive.
 * However, it takes O(n log k) time, because we need to go through every [num, count] pair and add it to the min-heap.
 */

public class TopKFrequentElements {
    public int[] topKFrequent(int[] nums, int k) {
        // element -> frequency
        Map<Integer, Integer> count = new HashMap<>();
        List<List<Integer>> frequencies = new ArrayList<>();

        // Fill frequencies with empty buckets.
        // Be mindful of off-by-one here; the frequency can equal nums.length.
        for (int i = 0; i <= nums.length; i++) frequencies.add(new ArrayList<>());

        // Calculate frequencies.
        for (int n : nums) count.put(n, count.getOrDefault(n, 0) + 1);

        // Add values to buckets based on frequencies.
        for (Map.Entry<Integer, Integer> entry : count.entrySet()) {
            frequencies.get(entry.getValue()).add(entry.getKey());
        }

        int[] res = new int[k];
        int index = 0;
        for (int i = frequencies.size() - 1; i > 0; i--) {
            for (int n : frequencies.get(i)) {
                // Remember this trick with index++!
                res[index++] = n;
                if (index == k) return res;
            }
        }
        return res;
    }
}
