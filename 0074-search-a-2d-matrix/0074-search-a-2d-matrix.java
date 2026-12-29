class Solution {
    public boolean searchMatrix(int[][] mat, int target) {
        int rows = mat.length, cols = mat[0].length;
        int low = 0, high = rows * cols - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int value = mat[mid / cols][mid % cols];
            if (value == target) return true;
            else if (value < target) low = mid + 1;
            else high = mid - 1;
        }
        return false;
    }
}