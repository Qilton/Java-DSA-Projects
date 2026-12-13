package week1_arrays_hashing;

import java.util.Arrays;
import java.util.HashMap;

public class TwoSum {
    public int[] twoSum(int[] nums, int target) {
//        Two Pointer (works if sorted)
//        int n=nums.length;
//        int i=0;
//        int j=n-1;
//        while(i<j){
//            int sum=nums[i]+nums[j];
//            if(sum == target){
//                return new int[]{i,j};
//            }else if(sum>target){
//                j--;
//            }else{
//                i++;
//            }
//        }
//        return new int[]{0,0};

        //    Hash Map
        HashMap<Integer,Integer> mpp=new HashMap<Integer, Integer>();
        int n = nums.length;
        for(int i=0;i<n;i++){
            int complement= target-nums[i];

            if(mpp.containsKey(complement)){
                    return new int[]{ mpp.get(complement),i};

            }
            mpp.put(nums[i],i);
        }
        return new int[]{0,0};
    }

    public static void main(String[] args){

    }
}
