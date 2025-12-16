package com.manage.realproject.intellij;

import java.util.Arrays;

import org.hibernate.result.Output;

public class ProductOFArrayExcept238 {

// Input: nums = [1,2,3,4]
// Output: [24,12,8,6]

public static void main(String[] args) {
ProductOFArrayExcept238 pr= new ProductOFArrayExcept238();
int[] nums = {1,2,3,4};
System.out.println(Arrays.toString(pr.productExceptSelf(nums)));
}

public int[] productExceptSelf(int[] nums) {

    int[] output= new int[nums.length];


    //calculating prefix
    for(int i=0;i<nums.length;i++){
        if(i==0){
            output[i]=1;
        }else{
            output[i]= output[i-1] * nums[i-1];
        }
    }
    // int[] suffix= new int[nums.length];


    //calculating suffix
    int suffix=1;
    for(int i=nums.length-1;i>=0;i--){
         if(i==nums.length-1){
            output[i]= output[i]* 1;
            suffix=nums[i];
        }else{
            output[i]= output[i ]* suffix;
            suffix=suffix * nums[i];
        }
    }
    return output;
    }
}
