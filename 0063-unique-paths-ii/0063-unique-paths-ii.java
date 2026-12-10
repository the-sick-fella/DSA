class Solution {
    public int uniquePathsWithObstacles(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int dp[][] = new int[m + 1][n + 1];

        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                if (i == m - 1 && j == n - 1) {
                    if (grid[i][j] == 0)
                        dp[m - 1][n - 1] = 1;
                    continue;
                }
                if (grid[i][j] == 1) {
                    dp[i][j] = 0;
                    continue;
                }

                int d = dp[i + 1][j];
                int r = dp[i][j + 1];
                dp[i][j] = d + r;
            }
        }
        return dp[0][0];
    }
}