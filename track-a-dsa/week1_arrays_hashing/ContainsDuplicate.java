package week1_arrays_hashing;

import common.Assert;

import java.util.HashSet;

/**
 * Day 1 - NeetCode 150: Contains Duplicate (LeetCode 217)
 * Return true if any value appears at least twice in nums, false if every element is distinct.
 */
public class ContainsDuplicate {
    public boolean containsDuplicate(int[] nums) {
        int n=nums.length;
        HashSet<Integer> dupes = new HashSet<>();
        for(int i=0;i<n;i++){
            dupes.add(nums[i]);
        }

        if(dupes.size()!=nums.length){
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        ContainsDuplicate sol = new ContainsDuplicate();
        Assert.check(sol.containsDuplicate(new int[]{1, 2, 3, 1}), true, "example 1");
        Assert.check(sol.containsDuplicate(new int[]{1, 2, 3, 4}), false, "example 2");
        Assert.check(sol.containsDuplicate(new int[]{1, 1, 1, 3, 3, 4, 3, 2, 4, 2}), true, "example 3");
    }
}
