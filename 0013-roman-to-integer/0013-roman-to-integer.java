class Solution {
    public int romanToInt(String s) {
        HashMap <Character, Integer> hash = new HashMap<>();
        hash.put('I', 1);
        hash.put('V', 5);
        hash.put('X', 10);
        hash.put('L', 50);
        hash.put('C', 100);
        hash.put('D', 500);
        hash.put('M', 1000);
        int sum = 0, len = s.length(), i = 0;
        while (i < len - 1) {
            int num1 = hash.get(s.charAt(i));
            int num2 = hash.get(s.charAt(i + 1));
            if (num1 < num2) {
                sum += num2 - num1;
                i += 2;
            }
            else {
                sum += num1;
                i++;
            }
        }
        if (i == len - 1) sum += hash.get(s.charAt(i));
        return sum;
    }
}