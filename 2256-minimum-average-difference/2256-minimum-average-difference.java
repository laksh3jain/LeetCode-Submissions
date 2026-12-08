class Solution {
    public int minimumAverageDifference(int[] nums) {
        int len = nums.length;
        int index = 0;
        long min_diff = Long.MAX_VALUE;
        long lsum = 0;
        long rsum = 0;
        long lavg, ravg;
        for (int i = 0; i < len; i++) rsum += nums[i];
        for (int i = 0; i < len; i++) {
            lsum += nums[i];
            rsum -= nums[i];
            lavg = lsum / (i + 1);
            if (i != len - 1) ravg = rsum / (len - i - 1);
            else ravg = 0;
            long diff = Math.abs(lavg - ravg);
            if (diff < min_diff) {
                min_diff = diff;
                index = i;
            }
        } 
        return index;
    }
}