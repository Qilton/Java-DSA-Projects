package week2_two_pointers_sliding_window;

import common.Assert;

/**
 * Day 10 - NeetCode 150: Container With Most Water (LeetCode 11)
 * Given an integer array heights of length n, find two lines that together with the x-axis
 * form a container that holds the most water. Return the maximum amount of water.
 * Target: O(n) time, O(1) extra space using two pointers.
 */
public class ContainerWithMostWater {
    public int maxArea(int[] heights) {
        // TODO: Implement from scratch (no AI!)
        int n=heights.length;
        int i=0;
        int j=n-1;
        int mA=0;
        while(i<j){
            int area=Math.min(heights[i],heights[j])*(j-i);
            if(area>mA){
                mA=area;
            }
            if(heights[i]<heights[j]){
                i++;
            }else{
                j--;
            }
        }
        return mA;
    }

    public static void main(String[] args) {
        ContainerWithMostWater sol = new ContainerWithMostWater();
        Assert.check(sol.maxArea(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7}), 49, "example 1");
        Assert.check(sol.maxArea(new int[]{1, 1}), 1, "example 2");
        Assert.check(sol.maxArea(new int[]{4, 3, 2, 1, 4}), 16, "equal outer walls");
        Assert.check(sol.maxArea(new int[]{1, 2, 1}), 2, "peak in middle");
    }
}
