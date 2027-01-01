class Solution {
    // Need to return minimum bag capacity - valid min = maxElement, valid max = totalSum (guaranteed True -> Case 2)
    // Predicate = canFit(nums, mid, k): can we pack nums into <= k bags of capacity mid?
    // FFFFFFTTTTT - [No, No, ..., Yes, Yes] -> need FIRST True ("Yes"). Hence minimization.
    // low = min - 1 = maxElement - 1 (guaranteed False), high = max = totalSum (guaranteed True)
    public int splitArray(int[] nums, int k) {
        int maxElement = 0;
        int totalSum = 0;
        for (int num : nums) {
            maxElement = Math.max(maxElement, num);
            totalSum += num;
        }

        int low = maxElement - 1;
        int high = totalSum;

        while (low + 1 < high) {
            int mid = low + (high - low) / 2;
            if (canFit(nums, mid, k)) {
                high = mid; // "Yes!" mid works; pull high left to try an even smaller bag
            } else {
                low = mid;  // "No!" bags were too small (used > k bags); push low right
            }
        }
        return high;
    }

    // Greedy bag-packer
    private boolean canFit(int[] nums, int bagCapacity, int k) {
        int bagsUsed = 1;
        int currentBagSum = 0;

        for (int num : nums) {
            if (currentBagSum + num > bagCapacity) {
                bagsUsed++;           // Close current bag and open a new one
                currentBagSum = num;  // Start the new bag with num
            } else {
                currentBagSum += num; // Fits in the current bag
            }
        }
        return bagsUsed <= k;
    }
}