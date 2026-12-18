package revision.week1;

import common.Assert;

import java.util.Arrays;

/**
 * Week 1 Revision: Product of Array Except Self (LeetCode 238)
 * Target: O(n) time, O(1) extra space (no prefix[]/suffix[] arrays, no division).
 */
public class ProductOfArrayExceptSelfRev {
    public int[] productExceptSelf(int[] nums) {
        int n=nums.length;
        int[] result=new int[n];
        result[0]=1;

        for(int i=1;i<n;i++){
            result[i]=result[i-1]*nums[i-1];
        }
        System.out.println("Result: "+ Arrays.toString(result));
        int suffix = 1;
        for(int i=n-1;i>=0;i--){
            result[i]*=suffix;
            suffix*=nums[i];
        }

        return result;
    }

    public static void main(String[] args) {
        ProductOfArrayExceptSelfRev sol = new ProductOfArrayExceptSelfRev();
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
