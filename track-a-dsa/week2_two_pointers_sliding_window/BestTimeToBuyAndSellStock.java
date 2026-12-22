package week2_two_pointers_sliding_window;

import common.Assert;

import javax.swing.*;

/**
 * Day 11 - NeetCode 150: Best Time to Buy and Sell Stock (LeetCode 121)
 * Given an array prices where prices[i] is the price of a given stock on the ith day,
 * return the maximum profit you can achieve from a single buy and a single future sell.
 * Return 0 if no profit is possible.
 * Target: O(n) time, O(1) extra space.
 */
public class BestTimeToBuyAndSellStock {
    public int maxProfit(int[] prices) {
        // TODO: Implement from scratch (no AI!)
        int n=prices.length;
        int max=0;
        int ll=Integer.MAX_VALUE;

        for(int i=0;i<n-1;i++){
            if(prices[i]<ll){
                ll=prices[i];
            }
            if((prices[i+1]-ll)>max){
                max=prices[i+1]-ll;
            }
        }

        return  max;
    }

    public static void main(String[] args) {
        BestTimeToBuyAndSellStock sol = new BestTimeToBuyAndSellStock();
        Assert.check(sol.maxProfit(new int[]{7, 1, 5, 3, 6, 4}), 5, "example 1");
        System.out.println("done");
        Assert.check(sol.maxProfit(new int[]{7, 6, 4, 3, 1}), 0, "example 2 (decreasing)");
        Assert.check(sol.maxProfit(new int[]{2, 4, 1}), 2, "min after best sell");
        Assert.check(sol.maxProfit(new int[]{5}), 0, "single day");
    }
}
