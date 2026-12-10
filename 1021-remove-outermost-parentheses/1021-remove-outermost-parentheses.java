class Solution {
    public String removeOuterParentheses(String s) {
        StringBuilder str = new StringBuilder("");
        int flag = 0;
        int len = s.length();
        for (int i = 0; i < len; i++) {
            if (s.charAt(i) == ')') flag--;
            if (flag != 0) str.append(s.charAt(i));
            if (s.charAt(i) == '(') flag++;
        }
        return str.toString();
    }
}