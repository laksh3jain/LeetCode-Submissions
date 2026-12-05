class Solution {
    public int reversePairs(int[] nums) {
        int n = nums.length;
        int[] temp = new int[n];
        long count = mergeSort(nums, temp, 0, n - 1);
        return (int) count;
    }

    private long mergeSort(int[] nums, int[] temp, int low, int high) {
        if (low >= high) return 0;
        int mid = low + (high - low) / 2;
        long count = 0;
        count += mergeSort(nums, temp, low, mid);
        count += mergeSort(nums, temp, mid + 1, high);
        count += countPairs(nums, low, mid, high);
        merge(nums, temp, low, mid, high);
        return count;
    }

    private long countPairs(int[] nums, int low, int mid, int high) {
        int j = mid + 1;
        long count = 0;
        for (int i = low; i <= mid; i++) {
            while (j <= high && (long) nums[i] > 2L * nums[j]) j++;
            count += j - (mid + 1);
        }
        return count;
    }

    private void merge(int[] nums, int[] temp, int low, int mid, int high) {
        int i = low;
        int j = mid + 1;
        int k = low;
        while (i <= mid && j <= high) {
            if (nums[i] <= nums[j]) temp[k++] = nums[i++];
            else temp[k++] = nums[j++];
        }
        while (i <= mid) temp[k++] = nums[i++];
        while (j <= high) temp[k++] = nums[j++];
        for (int p = low; p <= high; p++) nums[p] = temp[p];
    }
}