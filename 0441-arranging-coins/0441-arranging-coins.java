class Solution {
    public int arrangeCoins(int n) {
        if (n <= 2)
            return 1;
        int ans = 1;
        while (n >= 0) {
            n -= ans;
            ans++;
        }
        return ans - 2;
    }
}