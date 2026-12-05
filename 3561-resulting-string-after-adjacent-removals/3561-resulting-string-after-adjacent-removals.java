class Solution {
    public String resultingString(String s) {
        StringBuilder ans = new StringBuilder();
        for (char ch : s.toCharArray()) {
            int len = ans.length();
            if (len > 0) {
                int diff = Math.abs(ch-ans.charAt(len-1));
                if (diff == 1 || diff == 25) {
                    ans.deleteCharAt(len - 1);
                    continue;
                }
            }
            ans.append(ch);
        }
        return ans.toString();
    }
}