class Solution {
    public int splitArray(int[] nums, int k) {
        int low = 0, high = 0;
        for (int num : nums) {
            low = Math.max(low, num);
            high += num;
        }
        int ans = high;
        while (low <= high) {
            int mid = low + (high - low) / 2, count = 1, sum = 0;
            for (int num : nums) {
                if (sum + num <= mid) sum += num;
                else {
                    sum = num;
                    count++;
                }
            }
            System.out.println("(" + low + ", " + high + ") " + mid + ": " + count);
            if (count <= k) {
                ans = mid;
                high = mid - 1;
            }
            else low = mid + 1;
        }
        return ans;
    }
}