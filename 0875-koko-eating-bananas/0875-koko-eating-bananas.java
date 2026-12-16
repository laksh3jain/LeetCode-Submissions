class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1, high = 0, least = 1;
        for (int pile : piles) high = Math.max(high, pile);
        while (low <= high) {
            int mid = low + (high - low) / 2;
            long sum = 0;
            for (int pile : piles) sum += (pile + mid - 1) / mid;
            if (sum <= h) {
                high = mid - 1;
                least = mid;
            }
            else low = mid + 1;
        }
        return least;
    }
}