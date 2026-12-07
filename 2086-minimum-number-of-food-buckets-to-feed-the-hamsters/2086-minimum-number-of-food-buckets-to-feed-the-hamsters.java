class Solution {
    public int minimumBuckets(String s) {
        int n = s.length();
        int temp = -1;
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == 'H') {
                if (i > 0 && temp == i - 1) {
                    continue;
                } else if (i < n - 1 && s.charAt(i + 1) == '.') {
                    count++;
                    temp = i + 1;
                } else if (i > 0 && s.charAt(i - 1) == '.') {
                    count++;
                } else {
                    return -1;
                }
            }

        }
        return count;
    }
}