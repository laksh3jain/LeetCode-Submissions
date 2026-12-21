class Solution {
    public int splitArray(int[] nums, int k) {
        int low = 0;
        long high = 0;
        for (int num : nums) {
            low = Math.max(low, num);
            high += num;
        }
        long ans = high;
        while (low <= high) {
            long mid = low + (high - low) / 2, count = 1, sum = 0;
            for (int num : nums) {
                if ((long) sum + num <= mid) sum += num;
                else {
                    sum = num;
                    count++;
                }
            }
            if (count <= k) {
                ans = mid;
                high = mid - 1;
            }
            else low = (int) mid + 1;
        }
        return (int) ans;
    }
}