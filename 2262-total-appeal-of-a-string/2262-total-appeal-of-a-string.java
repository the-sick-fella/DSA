class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        Arrays.fill(last, -1);
        long ans = 0, prev = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            prev = prev + (i - last[c - 'a']);
            ans += prev;
            last[c - 'a'] = i;
        }
        return ans;
    }
}