class Solution {
    public int maxProfit(int[] nums, int fee) {
        int n = nums.length;
        int dp[] = new int[2];

        for (int i = n - 1; i >= 0; i--) {
            int temp[] = new int[2];
            for (int bought = 0; bought < 2; bought++) {
                int skip = dp[bought];
                int engage = 0;
                if (bought == 1)
                    engage = nums[i] - fee + dp[0];
                else
                    engage = -nums[i] + dp[1];

                temp[bought] = Math.max(skip, engage);
            }
            dp = temp;
        }
        return dp[0];
    }
}