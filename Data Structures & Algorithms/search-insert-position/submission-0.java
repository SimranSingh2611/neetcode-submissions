class Solution {
    public int searchInsert(int[] nums, int target) {
        // Need to return index - min = 0, max = n (bcoz element can be inserted at nth location if it's the largest element)
        // Predicate = condition(i): nums[i] >= target
        // FFFFFFTTTTT - need to find first true. Hence minimization. 
        // lo = min-1 = 0-1= -1, hi = max = n
        int low = -1, high = nums.length;

        while (low + 1 < high) {

            int mid = low + (high-low) / 2;

            if (nums[mid] >= target) {
                high = mid;
            } else {
                low = mid;
            }
        }

        return high;
        
    }
}