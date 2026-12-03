class Solution {
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] vis = new boolean[m][n];
        int count = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == '1' && !vis[i][j]) {
                    count++;
                    dfs(grid, m, n, vis, i, j);
                }
            }
        }
        return count;
    }

    void dfs(char[][] grid, int m, int n, boolean[][] vis, int i, int j) {
        vis[i][j] = true;
        if (i > 0 && grid[i - 1][j] == '1' && !vis[i - 1][j])
            dfs(grid, m, n, vis, i - 1, j);

        if (j > 0 && grid[i][j - 1] == '1' && !vis[i][j - 1])
            dfs(grid, m, n, vis, i, j - 1);

        if (i < m - 1 && grid[i + 1][j] == '1' && !vis[i + 1][j])
            dfs(grid, m, n, vis, i + 1, j);

        if (j < n - 1 && grid[i][j + 1] == '1' && !vis[i][j + 1])
            dfs(grid, m, n, vis, i, j + 1);
    }
}