class Solution {
  int countConnected(int V, ArrayList<ArrayList<Integer>> edges) {
    // code here
    int n = edges.size();
    Map<Integer, List<Integer>> map = new HashMap<>();
    for (ArrayList<Integer> edge : edges) {
      int n1 = edge.get(0);
      int n2 = edge.get(1);
      map.putIfAbsent(n1, new ArrayList<>());
      map.get(n1).add(n2);
      map.putIfAbsent(n2, new ArrayList<>());
      map.get(n2).add(n1);
    }

    int count = 0;
    boolean vis[] = new boolean[V];
    for (int i = 0; i < V; i++) {
      if (!vis[i]) {
        count++;
        dfs(map, vis, i);
      }
    }
    return count;
  }

  static void dfs(Map<Integer, List<Integer>> map, boolean[] vis, int i) {
    vis[i] = true;
    List<Integer> curr = map.get(i);
    if(curr == null) return;
    for (int vertex : curr) {
      if (!vis[vertex])
        dfs(map, vis, vertex);
    }
  }
}