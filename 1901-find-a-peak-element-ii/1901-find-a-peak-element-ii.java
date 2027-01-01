class Solution {
    public int[] findPeakGrid(int[][] mat) {
        int rows = mat.length, cols = mat[0].length;
        int low = 0, high = cols - 1;
        while (low <= high) {
            int col = low + (high - low) / 2;
            int row = maxElement(mat, col);
            boolean left = col == 0 || mat[row][col - 1] < mat[row][col], right = col == cols - 1 || mat[row][col] > mat[row][col + 1];
            if (left && right) return new int[] {row, col};
            else if (left) low = col + 1;
            else high = col - 1;
        }
        return new int[] {-1, -1};
    }
    
    private int maxElement(int[][] matrix, int column) {
        int max = Integer.MIN_VALUE, maxRow = 0;
        for (int i = 0; i < matrix.length; i++) if (max < matrix[i][column]) {
            max = matrix[i][column];
            maxRow = i;
        }
        return maxRow;
    }
}