class Solution {
    // Valid cut counts mid in nums1: min = 0, max = m
    // Because we check & return INSIDE the loop, mid must be able to visit every cut in [0, m]:
    // low = min - 1 = -1, high = max + 1 = m + 1
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        // Always binary-search on the shorter array so Py never goes out of [0, n]
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int m = nums1.length;
        int n = nums2.length;

        int low = -1;
        int high = m + 1;

        while (low + 1 < high) {
            int mid = low + (high - low) / 2; // mid = Px = elements taken from nums1 into left half
            int Py = (m + n + 1) / 2 - mid;   // elements taken from nums2 into left half

            // Left half border elements ("Left half waale")
            int x1 = (mid == 0) ? Integer.MIN_VALUE : nums1[mid - 1];
            int x2 = (Py == 0)  ? Integer.MIN_VALUE : nums2[Py - 1];

            // Right half border elements ("Right half waale")
            int x3 = (mid == m) ? Integer.MAX_VALUE : nums1[mid];
            int x4 = (Py == n)  ? Integer.MAX_VALUE : nums2[Py];

            if (x1 <= x4 && x2 <= x3) {
                if ((m + n) % 2 == 1) { // odd length -> only 1 median element.
                    return Math.max(x1, x2);
                }
                return (Math.max(x1, x2) + Math.min(x3, x4)) / 2.0;
            } else if (x1 > x4) {
                high = mid; // Took too many from nums1 -> shift cut left
            } else {
                low = mid;  // x2 > x3: Took too few from nums1 -> shift cut right
            }
        }

        return -1.0; // Unreachable: a valid split always exists in [0, m]
    }
}