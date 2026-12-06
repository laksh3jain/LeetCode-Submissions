class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0) return 0;
        HashSet <Integer> hash = new HashSet<>();
        int max = 0;
        for (int num : nums) {
            hash.add(num);
        }
        for (int num : hash) if (!hash.contains(num - 1)) {
            int cur = num;
            int count = 1;
            while (hash.contains(cur + 1)) {
            count++;
            cur += 1; 
            }
            max = Math.max(max, count);
        }
        return max;
    }
}