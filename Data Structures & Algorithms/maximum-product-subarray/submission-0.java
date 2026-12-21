class Solution {
    public int maxProduct(int[] nums) {

        int n = nums.length;

        int maxProd = Integer.MIN_VALUE;
        int prefix = 1;
        int suffix = 1;

        for (int i = 0; i < n; i++) {
            // Reset after encountering zero
            if (prefix == 0) {
                prefix = 1;
            }
            if (suffix == 0) {
                suffix = 1;
            }

            // Traverse from both directions
            prefix *= nums[i];
            suffix *= nums[n - 1 - i];

            // Update maximum product
            maxProd = Math.max(maxProd, Math.max(prefix, suffix));
        }

        return maxProd;
    }
}