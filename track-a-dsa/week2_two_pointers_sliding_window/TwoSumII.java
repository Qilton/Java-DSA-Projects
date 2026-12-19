package week2_two_pointers_sliding_window;

import common.Assert;

/**
 * Day 8 - NeetCode 150: Two Sum II - Input Array Is Sorted (LeetCode 167)
 * Return the 1-indexed positions [index1, index2] of the two numbers in a
 * 1-indexed sorted array that add up to target. Must use O(1) extra space.
 */
public class TwoSumII {
    public int[] twoSum(int[] numbers, int target) {
        // TODO: Implement from scratch (no AI!)
        int n=numbers.length;
        int i=0;
        int j=n-1;

        while(i<j){
            int sum=numbers[i]+numbers[j];
            if(sum==target){
                return new int[]{i+1,j+1};
            }else if(sum>target){
                j--;
            }else{
                i++;
            }
        }

        return new int[]{};
    }

    public static void main(String[] args) {
        TwoSumII sol = new TwoSumII();
        Assert.checkArray(sol.twoSum(new int[]{2, 7, 11, 15}, 9), new int[]{1, 2}, "example 1");
        Assert.checkArray(sol.twoSum(new int[]{2, 3, 4}, 6), new int[]{1, 3}, "example 2");
        Assert.checkArray(sol.twoSum(new int[]{-1, 0}, -1), new int[]{1, 2}, "negatives");
    }
}
