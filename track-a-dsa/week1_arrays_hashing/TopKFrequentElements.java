package week1_arrays_hashing;

import common.Assert;

import java.util.*;

/**
 * Day 3 - NeetCode 150: Top K Frequent Elements (LeetCode 347)
 * Given an integer array nums and an integer k, return the k most frequent elements.
 * You may return the answer in any order.
 */
public class TopKFrequentElements {
    public int[] topKFrequent(int[] nums, int k) {
        // TODO: Implement from scratch (no AI!)
        int n = nums.length;
        int[] result = new int[k];
    //    Min-heap O(nlogk)
        HashMap<Integer, Integer> mpp = new HashMap<>();
        PriorityQueue<Map.Entry<Integer, Integer>> minheap =
                new PriorityQueue<>(
                        (a, b) -> a.getValue() - b.getValue()
                );

        for (int i = 0; i < n; i++) {
            if (mpp.containsKey(nums[i])) {
                mpp.put(nums[i], mpp.get(nums[i]) + 1);
            } else {
                mpp.put(nums[i], 1);
            }
        }

        mpp.forEach((key, value) -> {
            minheap.offer(Map.entry(key, value));
            if (minheap.size() > k) {
                minheap.poll();
            }
        });

        for (int i = 0; i < k; i++) {
            result[i] = minheap.poll().getKey();
        }
        return result;
    }

    private static int[] sorted(int[] arr) {
        int[] copy = Arrays.copyOf(arr, arr.length);
        Arrays.sort(copy);
        return copy;
    }

    public static void main(String[] args) {
        TopKFrequentElements sol = new TopKFrequentElements();
        Assert.checkArray(
                sorted(sol.topKFrequent(new int[]{1, 1, 1, 2, 2, 3}, 2)),
                new int[]{1, 2},
                "example 1"
        );
        Assert.checkArray(
                sorted(sol.topKFrequent(new int[]{1}, 1)),
                new int[]{1},
                "example 2"
        );
        Assert.checkArray(
                sorted(sol.topKFrequent(new int[]{4, 1, -1, 2, -1, 2, 3}, 2)),
                new int[]{-1, 2},
                "negatives"
        );
    }
}
