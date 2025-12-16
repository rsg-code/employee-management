package com.manage.realproject.arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class RemoveDuplicatesSorted {

    public static void main(String[] args) {
        RemoveDuplicatesSorted solution = new RemoveDuplicatesSorted();
        int[] nums1 = { 1,1,1,2,2,3 };
        solution.removeDuplicates(nums1);
        // System.out.println(Arrays.toString(nums1));
    }

     public int removeDuplicates(int[] nums) {
        int k = 0;
        Map<Integer, Integer> countStore = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
               int count = countStore.getOrDefault(nums[i], 0);
                if (count < 2) {
                    countStore.put(nums[i],count + 1);
                    nums[k]=nums[i];
                    k++; 
                }
            
            }
            System.out.println(Arrays.toString(nums));
        
         return k;
    }
}
