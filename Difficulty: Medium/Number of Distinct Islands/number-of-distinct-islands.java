class Solution {
  public int distinctIslands(ArrayList<String> grid) {
    // code here
    int m = grid.size(), n = grid.get(0).length();
    boolean[][] vis = new boolean[m][n];
    Set<String> set = new HashSet<>();
    for (int i = 0; i < m; i++) {
      for (int j = 0; j < n; j++) {
        if (grid.get(i).charAt(j) == 'L' && !vis[i][j]) {
          List<Character> list = new ArrayList<>();
          dfs(grid, i, j, vis, list);
          StringBuilder sb = new StringBuilder();
          for (char c : list)
            sb.append(c);
          set.add(sb.toString());
        }
      }
    }
    return set.size();
  }

  static void dfs(ArrayList<String> grid, int i, int j, boolean[][] vis,
                  List<Character> shape) {
    int m = grid.size(), n = grid.get(0).length();
    vis[i][j] = true;

    if (i > 0 && grid.get(i - 1).charAt(j) == 'L' && !vis[i - 1][j]) {
      shape.add('U');
      dfs(grid, i - 1, j, vis, shape);
      shape.add('B');
    }

    if (j > 0 && grid.get(i).charAt(j - 1) == 'L' && !vis[i][j - 1]) {
      shape.add('L');
      dfs(grid, i, j - 1, vis, shape);
      shape.add('B');
    }

    if (i < m - 1 && grid.get(i + 1).charAt(j) == 'L' && !vis[i + 1][j]) {
      shape.add('D');
      dfs(grid, i + 1, j, vis, shape);
      shape.add('B');
    }

    if (j < n - 1 && grid.get(i).charAt(j + 1) == 'L' && !vis[i][j + 1]) {
      shape.add('R');
      dfs(grid, i, j + 1, vis, shape);
      shape.add('B');
    }
  }
}