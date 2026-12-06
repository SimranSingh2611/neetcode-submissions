
class Solution {
    public int trap(int[] height) {

        int n = height.length;

        int[] maxInLeftArr = new int[n];
        int[] maxInRightArr = new int[n];

        // Step 1: Calculate left maximums
        maxInLeftArr[0] = height[0];

        for (int i = 1; i < n; i++) {
            maxInLeftArr[i] = Math.max(
                maxInLeftArr[i - 1],
                height[i]
            );
        }

        // Step 2: Calculate right maximums
        maxInRightArr[n - 1] = height[n - 1];

        for (int i = n - 2; i >= 0; i--) {
            maxInRightArr[i] = Math.max(
                maxInRightArr[i + 1],
                height[i]
            );
        }

        // Step 3: Calculate total water directly
        int unitOfWater = 0;

        for (int i = 0; i < n; i++) {
            unitOfWater += Math.min(maxInLeftArr[i], maxInRightArr[i]) - height[i];
        }

        return unitOfWater;
    }
}
