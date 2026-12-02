class Solution {
    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        Queue<int[]> q = new ArrayDeque<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 2)
                    q.offer(new int[] { i, j });
            }
        }

        int ans = -1;
        while (!q.isEmpty()) {
            ans++;
            int size = q.size();
            for (int i = 0; i < size; i++) {
                int[] idx = q.poll();
                int r = idx[0];
                int c = idx[1];
                if (r > 0 && grid[r - 1][c] == 1) {
                    grid[r - 1][c] = 2;
                    q.offer(new int[] { r - 1, c });
                }
                if (c > 0 && grid[r][c - 1] == 1) {
                    grid[r][c - 1] = 2;
                    q.offer(new int[] { r, c - 1 });
                }
                if (r < m - 1 && grid[r + 1][c] == 1) {
                    grid[r + 1][c] = 2;
                    q.offer(new int[] { r + 1, c });
                }
                if (c < n - 1 && grid[r][c + 1] == 1) {
                    grid[r][c + 1] = 2;
                    q.offer(new int[] { r, c + 1 });
                }
            }
        }
        for (int r[] : grid) {
            for (int val : r) {
                if (val == 1)
                    return -1;
            }
        }
        return ans == -1 ? 0 : ans;
    }
}