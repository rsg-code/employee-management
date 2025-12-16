package com.manage.realproject.arrays;

import java.util.Arrays;

public class Practise2 {

    public static void main(String[] args) {
        Practise2 solution = new Practise2();
        int[] nums1 = { 1, 2, 3, 3, 3, 2, 2 };
        int m = 3;
        solution.removeElement(nums1, m);
        System.out.println(Arrays.toString(nums1));
    }

    public int removeElement(int[] nums, int val) {

        int k = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != val) {
                nums[k] = nums[i];
                k++;
            }
        }
        System.err.println(k);
        return k;
    }
}
