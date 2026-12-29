class Solution {
    public int search(int[] nums, int target) {
        // Need to return index - min = 0, max = n-1
        // Predicate = condition(i): nums[i] >= target
        // FFFFFFTTTTT - need to find first true. Hence minimization. 
        // lo = min-1 = 0-1= -1, hi = max = n-1
        int low = -1, high = nums.length-1;
        while(low + 1 < high) {
            int mid = low + ((high - low) / 2);
            if (nums[mid] >= target) {
                high = mid;
            } else {
                low = mid;
            }
        }
        return high < nums.length && nums[high] == target ? high : -1;
    }
}