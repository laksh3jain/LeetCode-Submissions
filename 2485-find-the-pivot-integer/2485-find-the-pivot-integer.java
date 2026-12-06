class Solution {
    public int pivotInteger(int n) {
        for (long i = 1; i <= n; i++) {
            long lsum = i * (i + 1) / 2;
            long rsum = n * (n + 1) / 2;
            rsum -= lsum - i;
            if (lsum == rsum) return (int) i;
        }
        return -1;

    }
}