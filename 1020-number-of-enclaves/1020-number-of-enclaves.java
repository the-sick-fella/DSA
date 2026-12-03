class Solution {
    public int numEnclaves(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        for (int j = 0; j < n; j++) {
            if (grid[0][j] == 1)
                dfs(grid, m, n, 0, j);
        }

        for (int j = 0; j < n; j++) {
            if (grid[m - 1][j] == 1)
                dfs(grid, m, n, m - 1, j);
        }

        for (int i = 0; i < m; i++) {
            if (grid[i][0] == 1)
                dfs(grid, m, n, i, 0);
        }

        for (int i = 0; i < m; i++) {
            if (grid[i][n - 1] == 1)
                dfs(grid, m, n, i, n - 1);
        }

        int count = 0;
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n - 1; j++) {
                if (grid[i][j] == 1)
                    count++;
            }
        }
        return count;
    }

    void dfs(int[][] grid, int m, int n, int i, int j) {
        grid[i][j] = 0;
        if (i > 0 && grid[i - 1][j] == 1)
            dfs(grid, m, n, i - 1, j);

        if (j > 0 && grid[i][j - 1] == 1)
            dfs(grid, m, n, i, j - 1);

        if (i < m - 1 && grid[i + 1][j] == 1)
            dfs(grid, m, n, i + 1, j);

        if (j < n - 1 && grid[i][j + 1] == 1)
            dfs(grid, m, n, i, j + 1);
    }
}