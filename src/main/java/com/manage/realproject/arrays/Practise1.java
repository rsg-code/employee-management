package com.manage.realproject.arrays;

import java.util.Arrays;

class Solution {

    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums1 = {1,2,3,0,0,0};
        int m =3;
        int[] nums2 ={2,5,6};
        solution.merge(nums1, m, nums2, nums2.length);
        System.out.println(Arrays.toString(nums1));
    }


    public void merge(int[] nums1, int m, int[] nums2, int n) {


        int i= m-1;
        int j= n-1;
        int k = m + n -1;

        while (j>=0) {
            if(i >=0 && nums1[i]>nums2[j]){
            nums1[k]=nums1[i];
            k--;
            i--;

        }else{
            nums1[k]=nums2[j];
            j--;
            k--;
        }
        }

    }
}