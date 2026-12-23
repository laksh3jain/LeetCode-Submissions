class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) {
            int[] temp = nums2;
            nums2 = nums1;
            nums1 = temp;
        }
        int len1 = nums1.length, len2 = nums2.length;
        int l = (len1 + len2 + 1) / 2;
        int low1 = Math.max(0, l - len2), high1 = Math.min(len1, l);
        int l1 = Integer.MIN_VALUE, l2 = Integer.MIN_VALUE, r1 = Integer.MAX_VALUE, r2 = Integer.MAX_VALUE;
        while (low1 <= high1) {
            int mid1 = low1 + (high1 - low1) / 2;
            int mid2 = l - mid1;
            if (mid1 <= 0) l1 = Integer.MIN_VALUE;
            else l1 = nums1[mid1 - 1];
            if (mid2 <= 0) l2 = Integer.MIN_VALUE;
            else l2 = nums2[mid2 - 1];
            if (mid1 >= len1) r1 = Integer.MAX_VALUE;
            else r1 = nums1[mid1];
            if (mid2 >= len2) r2 = Integer.MAX_VALUE;
            else r2 = nums2[mid2];
            if (l1 <= r2 && l2 <= r1) break;
            else if (l1 > r2) high1 = mid1 - 1;
            else if (l2 > r1) low1 = mid1 + 1;
        }
        if ((len1 + len2) % 2 == 0) return (Math.max(l1, l2) + Math.min(r1, r2)) / 2.0;
        else return (double) Math.max(l1, l2);
    }
}