class Solution {
    // Need to return eating speed - valid min = 1, valid max = maxPile (answer guaranteed)
    // Predicate = canFinishInTime(piles, mid, h)
    // FFFFFFTTTTT - need to find first true. Hence minimization.
    // low = min - 1 = 0, high = max = maxPile
    public int minEatingSpeed(int[] piles, int h) {
        int maxPile = 0;
        for (int pile : piles) {
            maxPile = Math.max(maxPile, pile);
        }

        int low = 0;
        int high = maxPile;

        while (low + 1 < high) {
            int mid = low + (high - low) / 2;

            if (canFinishInTime(piles, mid, h)) {
                high = mid;
            } else {
                low = mid;
            }
        }
        return high;
    }

    private boolean canFinishInTime(int[] piles, int speed, int hourLimit) {
        long hoursSpent = 0;
        for (int pile : piles) {
            hoursSpent += (pile + (long) speed - 1) / speed;
            if (hoursSpent > hourLimit) {
                return false;
            }
        }
        return true;
    }
}