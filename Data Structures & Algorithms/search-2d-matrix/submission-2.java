class Solution {
    // Need to return boolean that revovles around index - min = 0, max = mn-1
    // But no answer is also possible.
    // Predicate = condition(i): nums[i] > target
    // FFFFFFTTTTT - need to find first true. Hence minimization. 
    // lo = min-1 = 0-1= -1, hi = max+1 = mn
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;

        if (m == 0 || n == 0) {
            return false;
        }

        int low = -1;
        int high = m*n;

        while (low + 1 < high) {
            int mid = low + (high - low)/2;
            int num = matrix[mid/n][mid%n];

            if (num == target)
                return true;
            else if (num > target) {
                high = mid;
            } else {
                low = mid;
            }
        }

        return false;
    }
}