package leetcode.solutions.medium.heaps;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;

/**
 * Pattern: min-heap
 * Time complexity: O(k * log k)
 * Space complexity: O(k), for the heap and the visited set.
 * 
 * Intuition: a brute-force approach consists of generating all possible pairs, sorting them in increasing order, and returning the first k pairs.
 * This takes O(m * n + ((m * n) log (m * n))) and causes TLE on LeetCode.
 * But we know that nums1 and nums2 are sorted in non-decreasing order, so we can use that to our advantage.
 * We can select minimum pairs one by one, and the matrix of combinations is explored from the indices of the last pair we popped. 
 * For example, if the last pair we selected had indices i=0 and j=0, we will then check [i=0, j=1] and [i=1, j=0]. 
 * We place these in min-heap, as it will tell us what is the next "smallest" pair.
 * Note that this process may generate duplicates, so we need to keep track of what was already visited to avoid wrong results.
 */

public class FindKPairsWithSmallestSums {
    private record Pair<A, B>(A first, B second) {}

    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        int n = nums1.length;
        int m = nums2.length;

        // int[] = [nums1[i] + nums2[j], i, j]
        Queue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        List<List<Integer>> res = new ArrayList<>();
        Set<Pair<Integer, Integer>> visited = new HashSet<>();

        minHeap.offer(new int[]{ nums1[0] + nums2[0], 0, 0 });
        visited.add(new Pair<>(0, 0));

        while (res.size() < k && !minHeap.isEmpty()) {
            int[] top = minHeap.poll();
            int i = top[1];
            int j = top[2];

            res.add(List.of(nums1[i], nums2[j]));

            if (i + 1 < n && !visited.contains(new Pair<>(i + 1, j))) {
                minHeap.offer(new int[] { nums1[i + 1] + nums2[j], i + 1, j });
                visited.add(new Pair<>(i + 1, j));
            }

            if (j + 1 < m && !visited.contains(new Pair<>(i, j + 1))) {
                minHeap.offer(new int[] { nums1[i] + nums2[j + 1], i, j + 1 });
                visited.add(new Pair<>(i, j + 1));
            }
        }
        return res;
    }
}
