class Solution {
    public int maxArea(int[] height) {

        // Start with the maximum possible width
        int left = 0;
        int right = height.length - 1;

        int max = 0;

        while (left < right) {

            // Calculate current container area
            int width = right - left;

            int minHeight = Math.min(height[left],height[right]);

            int area = minHeight * width;

            // Update maximum area
            max = Math.max(max, area);

            // Move the shorter wall
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return max;
    }
}