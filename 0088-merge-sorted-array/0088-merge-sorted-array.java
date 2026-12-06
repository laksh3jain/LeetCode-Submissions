class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int x = n;
        for (int i = nums1.length -1; i >= x; i--) {
            nums1[i] = nums1[i - x];
        }
        int y = 0, i = 0;
        while (x < nums1.length && y < nums2.length) {
            if (nums1[x] <= nums2[y]) {
                nums1[i] = nums1[x];
                x++;
                i++;
            }
            else {
                nums1[i] = nums2[y];
                y++;
                i++;
            }
        }
        while (x < nums1.length) {
            nums1[i] = nums1[x];
            x++;
            i++;
        }
        while (y < nums2.length) {
            nums1[i] = nums2[y];
            y++;
            i++;
        }
    }
}