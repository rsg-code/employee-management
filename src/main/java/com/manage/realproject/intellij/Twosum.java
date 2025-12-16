package com.manage.realproject.intellij;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Twosum {
    public int[] twoSum(int[] nums, int target) {

        Map<Integer,Integer> map = new HashMap<Integer,Integer>();
        for(int i =0 ; i < nums.length; i++){

            int diff = target - nums[i];
            if(map.containsKey(diff)){
                return new int[]{map.get(diff),i};
            }
            map.put(nums[i],i);
        }
        return null;
     }  
    
    public static void main(String[] args) {
        Twosum twoSum = new Twosum();
        int[] result = twoSum.twoSum(new int[]{2,3,4,5   ,6}, 8);
        if (result != null) {
            System.out.println(Arrays.toString(result)); // prints indices nicely
            // Or individually:
            System.out.println("Index1: " + result[0] + ", Index2: " + result[1]);
        } else {
            System.out.println("No match");
        }
    }


    }
