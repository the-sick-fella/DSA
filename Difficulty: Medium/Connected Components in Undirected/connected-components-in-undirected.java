class Solution {
    public ArrayList<ArrayList<Integer>> getComponents(int V, int[][] edges) {
        // code here
        List<List<Integer>> adj = new ArrayList<>();
        for(int v = 0; v<V; v++){
            adj.add(new ArrayList<>());
        }

        for(int e[] : edges){
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        ArrayList<Integer> curr = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();
        boolean vis[] = new boolean[V];

        for(int v = 0; v<V; v++){
            if(vis[v]) continue;
            curr.add(v);
            q.offer(v);
            vis[v] = true;

            while(!q.isEmpty()){
                int node = q.poll();
                for(int nbr : adj.get(node)){
                    if(!vis[nbr]){
                        curr.add(nbr);
                        q.offer(nbr);
                        vis[nbr] = true;
                    }
                }
            }

            ans.add(new ArrayList<>(curr));
            curr = new ArrayList<>();
        }
        return ans;
    }
}