class Solution {
    public int findMin(int[] nums) {
        // Need to return the element or nums[index] - valid min = 0, valid max = nums.length-1
        // Predicate - nums[mid] <= lastElem
        // FFFFFFTTTTT - first true will be the minimum element. Hence minization. 
        // low = min-1 = -1, high = max = nums.length-1
        int left = -1, right = nums.length-1;
        int lastElem = nums[nums.length-1];
        
        while (left + 1 < right) {
            int mid = left + (right - left)/2;

            if (nums[mid] <= lastElem)
                right = mid;
            else
                left = mid;
        }

        return nums[right];
    }
}