class Solution {
    public String resultingString(String s) {
        Stack <Character> stack= new Stack<>();
        int len = s.length();
        for (int i = 0; i < len; i++) {
            if (stack.isEmpty() || !(Math.abs(stack.peek() - s.charAt(i)) == 1 || Math.abs(stack.peek() - s.charAt(i)) == 25)) stack.push(s.charAt(i));
            else stack.pop();
        }
        StringBuilder ans = new StringBuilder();
        for (char c : stack) ans.append(c);
        return ans.toString();
    }
}