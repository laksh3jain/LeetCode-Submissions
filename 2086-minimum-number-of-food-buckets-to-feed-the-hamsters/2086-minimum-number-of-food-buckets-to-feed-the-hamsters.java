class Solution {
    public int minimumBuckets(String hamsters) {
        char[] arr = hamsters.toCharArray();
        int len = arr.length;
        if (len < 2) {
            if (arr[0] == 'H') return -1;
            if (arr[0] == '.') return 0;
        }
        int count = 0;
        for (int i = 0; i < len; i++) if (arr[i] == 'H') {
            if ((i == 0 || i == len - 2) && arr[i + 1] == 'H') return -1;
            else if ((i != 0 && arr[i - 1] == 'F') || (i != len - 1 && arr[i + 1] == 'F')) continue;
            else if (i < len - 1 && arr[i + 1] == '.') {
                arr[i + 1] = 'F';
                count++;
            } 
            else if (i > 0 && arr[i - 1] == '.') {
                arr[i - 1] = 'F';
                count++;
            }
            else return -1;
        }
        return count;
    }
}