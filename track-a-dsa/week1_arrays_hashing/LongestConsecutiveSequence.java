package week1_arrays_hashing;

import common.Assert;

import java.util.HashSet;
import java.util.PriorityQueue;

/**
 * Day 6 - NeetCode 150: Longest Consecutive Sequence (LeetCode 128)
 * Given an unsorted array of integers nums, return the length of the longest consecutive elements sequence.
 * Must run in O(n) time.
 */
public class LongestConsecutiveSequence {
    public int longestConsecutive(int[] nums) {
        // TODO: Implement from scratch (no AI!)
        HashSet<Integer> set=new HashSet<Integer>();
        for(int i:nums){
            set.add(i);
        }
        int l=0;

        for(int i:set){
            int len=1;
            if(!set.contains(i-1)){
                while (set.contains(i+1)){
                    len=len+1;
                    i++;
                }
            }
            if(len>l){
                l=len;
            }
        }
        return l;
    }

    public static void main(String[] args) {
        LongestConsecutiveSequence sol = new LongestConsecutiveSequence();
        Assert.check(sol.longestConsecutive(new int[]{100, 4, 200, 1, 3, 2}), 4, "example 1");
        Assert.check(sol.longestConsecutive(new int[]{0, 3, 7, 2, 5, 8, 4, 6, 0, 1}), 9, "example 2 (duplicates)");
        Assert.check(sol.longestConsecutive(new int[]{}), 0, "empty array");
        Assert.check(sol.longestConsecutive(new int[]{-2, -3, -1, 5}), 3, "negatives");
    }
}
