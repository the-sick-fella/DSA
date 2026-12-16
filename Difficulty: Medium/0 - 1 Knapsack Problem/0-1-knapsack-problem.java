class Solution {
  public int knapsack(int weight, int val[], int wt[]) {
    // code here
    int n = val.length;
    int dp[][] = new int[n + 1][weight + 1];
    // for(int r[]:dp) Arrays.fill(r, -1);
    for (int idx = n - 1; idx >= 0; idx--) {
      for (int W = 0; W <= weight; W++) {
        int skip = dp[idx + 1][W];
        int pick = 0;
        if (wt[idx] <= W)
          pick = val[idx] + dp[idx + 1][W - wt[idx]];
        dp[idx][W] = Math.max(pick, skip);
      }
    }
    return dp[0][weight];
  }
}