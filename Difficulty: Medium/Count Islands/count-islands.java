class Solution {
  public int countIslands(ArrayList<String> mat) {
    int m = mat.size();
    int n = mat.get(0).length();
    char[][] grid = new char[m][n];
    int x = 0, y = 0;
    for (String s : mat) {
      for (char c : s.toCharArray()) {
        grid[x][y++] = c;
        if (y == n) {
          x++;
          y = 0;
        }
      }
    }

    boolean[][] vis = new boolean[m][n];
    int count = 0;
    for (int i = 0; i < m; i++) {
      for (int j = 0; j < n; j++) {
        if (grid[i][j] == 'L' && !vis[i][j]) {
          count++;
          dfs(grid, m, n, vis, i, j);
        }
      }
    }
    return count;
  }

  void dfs(char[][] grid, int m, int n, boolean[][] vis, int r, int c) {
    vis[r][c] = true;
    for (int i = -1; i <= 1; i++) {
      for (int j = -1; j <= 1; j++) {
        if (r + i >= 0 && r + i < m && c + j >= 0 && c + j < n &&
            grid[r + i][c + j] == 'L' && !vis[r + i][c + j])
          dfs(grid, m, n, vis, r + i, c + j);
      }
    }
  }
}