class Solution {
  public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
    // Code here
    int n = adj.size();
    boolean[] vis = new boolean[n];
    for (int i = 0; i < n; i++) {
      if (!vis[i])
        if (dfs(adj, vis, i, n + 1))
          return true;
    }
    return false;
  }

  static boolean dfs(ArrayList<ArrayList<Integer>> adj, boolean[] vis, int i,
                     int prev) {
    vis[i] = true;
    for (int nbr : adj.get(i)) {
      if (prev == nbr)
        continue;

      if (vis[nbr])
        return true;

      if (dfs(adj, vis, nbr, i))
        return true;
    }
    return false;
  }
}