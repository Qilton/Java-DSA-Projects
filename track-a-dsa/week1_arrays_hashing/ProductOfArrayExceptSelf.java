package week1_arrays_hashing;

import common.Assert;

import java.util.Arrays;

/**
 * Day 4 - NeetCode 150: Product of Array Except Self (LeetCode 238)
 * Return an array answer such that answer[i] is equal to the product of all the elements of nums except nums[i].
 * Must run in O(n) time and without using the division operation.
 */
public class ProductOfArrayExceptSelf {
    public int[] productExceptSelf(int[] nums) {
        // TODO: Implement from scratch (no AI!)

        int n=nums.length;
        int[] result=new int[n];
        result[0]=1;
        result[n-1]=1;
        for(int i=1;i<n;i++){
            result[i]=nums[i-1]*result[i-1];
        }
        int suffix = 1;
        for(int i=n-1;i>=0;i--){
            result[i]*=suffix;
            suffix*=nums[i];
        }


        return result;
    }

    public static void main(String[] args) {
        ProductOfArrayExceptSelf sol = new ProductOfArrayExceptSelf();
        Assert.checkArray(
                sol.productExceptSelf(new int[]{1, 2, 3, 4}),
                new int[]{24, 12, 8, 6},
                "example 1"
        );
        Assert.checkArray(
                sol.productExceptSelf(new int[]{-1, 1, 0, -3, 3}),
                new int[]{0, 0, 9, 0, 0},
                "example 2 (contains zero)"
        );
        Assert.checkArray(
                sol.productExceptSelf(new int[]{0, 0, 2, 3}),
                new int[]{0, 0, 0, 0},
                "multiple zeros"
        );
    }
}
