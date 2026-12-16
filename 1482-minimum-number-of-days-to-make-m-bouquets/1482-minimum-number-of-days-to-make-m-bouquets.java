class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        if ((long) k * m > bloomDay.length) return -1;
        int low = Integer.MAX_VALUE, high = 0;
        for (int day : bloomDay) {
            low = Math.min(low, day);
            high = Math.max(high, day);
        }
        int ans = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int bouquets = 0, count = 0;
            for (int day : bloomDay) {
                if (day <= mid) {
                    count++;
                    if (count == k) {
                        bouquets++;
                        count = 0;
                    }
                } 
                else count = 0;
                if (bouquets >= m) break;
            }
            if (bouquets >= m) {
                ans = mid;
                high = mid - 1;
            }
            else low = mid + 1;
        }
        return ans;
    }
}