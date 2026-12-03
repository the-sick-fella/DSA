class Solution {
    public int findCircleNum(int[][] grid) {
        int count = 0;
        int n = grid.length;
        boolean [] vis = new boolean[n];
        for(int i = 0; i<n; i++){
            if(!vis[i]){
                dfs(grid, vis, i);
                count++;
            }
        }
        return count;
    }

    void dfs(int [][] grid, boolean [] vis, int i){
        vis[i] = true;
        int row [] = grid[i];
        for(int j = 0; j<grid.length; j++){
            if(j!=i && row[j]==1 && !vis[j]) dfs(grid, vis, j);
        }
    }
}