class Solution {
    public int secondHighest(String s) {
        int max = -1, secMax = -1;
        for (int i = 0; i < s.length(); i++) {
            int num = s.charAt(i) - '0';
            if (num < 0 || num > 9) continue;
            if (num > max) {
                secMax = max;
                max = num;
            }
            else if (num != max && num > secMax) secMax = num;
        }
        return secMax;
    }
}