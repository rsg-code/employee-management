package com.manage.realproject.intellij;

class MaximumProductSubArray152 {

    public static void main(String[] args) {
        MaximumProductSubArray152 pr = new MaximumProductSubArray152();
        int[] nums = {-2, 3, -4};
        int daa = pr.maxProduct(nums);
        System.out.println("HII" + daa);
    }

    public int maxProduct(int[] nums) {
       int maxProd = nums[0];
        int minProd = nums[0];
        int result = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int curr = nums[i];
            int temp = maxProd;

            maxProd = Math.max(curr, Math.max(curr * maxProd, curr * minProd));
            minProd = Math.min(curr, Math.min(curr * temp, curr * minProd));

            result = Math.max(result, maxProd);
        }

        return result;
    }
}