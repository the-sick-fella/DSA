class Solution {
  public int maximumPoints(int mat[][]) {
    // code here
    int n = mat.length;
    int dp[] = new int[3];
    for (int j = 0; j < 3; j++)
      dp[j] = mat[n - 1][j];

    for (int i = n - 2; i >= 0; i--) {
      int temp[] = new int[3];
      for (int j = 2; j >= 0; j--) {
        int points = 0;
        for (int col = 0; col < 3; col++) {
          if (col == j)
            continue;
          points = Math.max(points, dp[col]);
        }
        temp[j] = points + mat[i][j];
      }
      dp = temp;
    }

    int ans = 0;
    for (int val : dp)
      ans = Math.max(ans, val);
    return ans;
  }
}