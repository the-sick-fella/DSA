class Solution {
    public int[][] floodFill(int[][] grid, int sr, int sc, int color) {
        int m = grid.length;
        int n = grid[0].length;
        int initColor = grid[sr][sc];
        if(color != initColor) dfs(grid, m, n, sr, sc, color, initColor);
        return grid;
    }

    void dfs(int[][] grid, int m, int n, int i, int j, int color, int initColor) {
        grid[i][j] = color;
        if (i > 0 && grid[i - 1][j] == initColor)
            dfs(grid, m, n, i - 1, j, color, initColor);

        if (j > 0 && grid[i][j - 1] == initColor)
            dfs(grid, m, n, i, j - 1, color, initColor);

        if (i < m - 1 && grid[i + 1][j] == initColor)
            dfs(grid, m, n, i + 1, j, color, initColor);

        if (j < n - 1 && grid[i][j + 1] == initColor)
            dfs(grid, m, n, i, j + 1, color, initColor);
    }
}