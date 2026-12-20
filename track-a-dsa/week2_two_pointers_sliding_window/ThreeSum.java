package week2_two_pointers_sliding_window;

import common.Assert;

import java.util.*;

/**
 * Day 9 - NeetCode 150: 3Sum (LeetCode 15)
 * Return all unique triplets [nums[i], nums[j], nums[k]] such that i != j, i != k, j != k,
 * and nums[i] + nums[j] + nums[k] == 0. Solution set must not contain duplicate triplets.
 */
public class ThreeSum {
    public List<List<Integer>> threeSum(int[] nums) {
        //HashTable Method
//        HashSet<List<Integer>> result = new HashSet<>();
//        int n = nums.length;
//        for (int i = 0; i < n; i++) {
//            HashMap<Integer, Integer> mpp = new HashMap<Integer, Integer>();
//            for (int j = i + 1; j < n; j++) {
//
//                int comp = -(nums[j] + nums[i]);
//                if (mpp.containsKey(comp)) {
//                    List<Integer> l = new ArrayList<>();
//                    l.add(nums[i]);
//                    l.add(nums[j]);
//                    l.add(comp);
//                    Collections.sort(l);
//                    result.add(l);
//                }
//                mpp.put(nums[j], j);
//
//            }
//        }
//        return new ArrayList<>(result);

        //Two pointer
        List<List<Integer>> result = new ArrayList<>();
        int n = nums.length;
        Arrays.sort(nums);
        for (int i = 0; i < n; i++) {
            int j = i + 1;
            int k = n - 1;
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            if (nums[i] > 0) break;
            while (j < k) {
                int sum=nums[j]+nums[k];
                if (sum== -nums[i]) {
                    result.add(Arrays.asList(nums[i], nums[j], nums[k]));
                    j++;
                    k--;
                    while (j < k && nums[j] == nums[j - 1]) j++;

                    while (j < k && nums[k] == nums[k + 1]) k--;

                } else if (sum>= -nums[i]) {
                    k--;
                } else {
                    j++;
                }
            }
        }
        return result;
    }

    private static List<List<Integer>> normalize(List<List<Integer>> triplets) {
        List<List<Integer>> copy = new ArrayList<>();
        for (List<Integer> t : triplets) {
            List<Integer> sorted = new ArrayList<>(t);
            Collections.sort(sorted);
            copy.add(sorted);
        }
        copy.sort(Comparator.comparingInt((List<Integer> a) -> a.get(0))
                .thenComparingInt(a -> a.get(1))
                .thenComparingInt(a -> a.get(2)));
        return copy;
    }

    public static void main(String[] args) {
        ThreeSum sol = new ThreeSum();

        Assert.check(
                normalize(sol.threeSum(new int[]{-1, 0, 1, 2, -1, -4})),
                Arrays.asList(Arrays.asList(-1, -1, 2), Arrays.asList(-1, 0, 1)),
                "example 1"
        );
        Assert.check(
                normalize(sol.threeSum(new int[]{0, 1, 1})),
                Collections.emptyList(),
                "example 2 (no triplets)"
        );
        Assert.check(
                normalize(sol.threeSum(new int[]{0, 0, 0, 0})),
                Collections.singletonList(Arrays.asList(0, 0, 0)),
                "all zeros (dedup)"
        );
    }
}
