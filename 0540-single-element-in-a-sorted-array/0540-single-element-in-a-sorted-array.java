class Solution {
    public int singleNonDuplicate(int[] nums) {
        int low = 0, high = nums.length - 1;
        while (low <= high) {
            if (low == high) return nums[low];
            int mid = low + (high - low) / 2;
            if ((mid - low) % 2 == 1) {
                if (nums[mid] == nums[mid - 1]) low = mid + 1;
                else high = mid - 1;
            }
            else {
                if (nums[mid] == nums[mid + 1]) low = mid + 2;
                else if (nums[mid] == nums[mid - 1]) high = mid - 2;
                else return nums[mid];
            }
        }
        return -1;
    }
}
