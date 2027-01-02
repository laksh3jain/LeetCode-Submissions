class Solution {
    public int romanToInt(String s) {
        int sum = 0, len = s.length(), i = 0;
        while (i < len - 1) {
            int num1 = value(s.charAt(i));
            int num2 = value(s.charAt(i + 1));
            if (num1 < num2) {
                sum += num2 - num1;
                i += 2;
            }
            else {
                sum += num1;
                i++;
            }
        }
        if (i == len - 1) sum += value(s.charAt(i));
        return sum;
    }
    public static int value(char c) {
        switch (c) {
            case 'I': return 1;
            case 'V': return 5;
            case 'X': return 10;
            case 'L': return 50;
            case 'C': return 100;
            case 'D': return 500;
            case 'M': return 1000;
            default: return 0;
        }
    }
}