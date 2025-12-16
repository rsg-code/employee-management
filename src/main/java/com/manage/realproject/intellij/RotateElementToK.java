package com.manage.realproject.intellij;

import java.util.Arrays;

public class RotateElementToK {


    public static void main(String[] args) {
        RotateElementToK to = new RotateElementToK();
       int[] nums = {1,2,3,4,5,6,7};
        to.rotate( nums,7);
        System.out.println(Arrays.toString(nums));
    }

    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k % n;
        System.out.println("K : "  + k);

        reverse(nums, 0, n - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, n - 1);
    }

    private void reverse(int[] nums, int start, int end) {
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }
}
