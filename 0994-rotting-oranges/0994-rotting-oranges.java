class Solution {
    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        Queue<int[]> q = new ArrayDeque<>();
        boolean rotten[][] = new boolean[m][n];
        int count = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 2) {
                    q.offer(new int[] { i, j });
                    rotten[i][j] = true;
                } else if (grid[i][j] == 1)
                    count++;
            }
        }

        if (count == 0)
            return 0;

        int ans = -1;
        while (!q.isEmpty()) {
            ans++;
            int size = q.size();
            for (int i = 0; i < size; i++) {
                int[] idx = q.poll();
                int r = idx[0];
                int c = idx[1];
                if (r > 0 && grid[r - 1][c] == 1 && !rotten[r - 1][c]) {
                    count--;
                    rotten[r - 1][c] = true;
                    q.offer(new int[] { r - 1, c });
                }
                if (c > 0 && grid[r][c - 1] == 1 && !rotten[r][c-1]) {
                    count--;
                    rotten[r][c - 1] = true;
                    q.offer(new int[] { r, c - 1 });
                }
                if (r < m - 1 && grid[r + 1][c] == 1 && !rotten[r+1][c]) {
                    count--;
                    rotten[r + 1][c] = true;
                    q.offer(new int[] { r + 1, c });
                }
                if (c < n - 1 && grid[r][c + 1] == 1 && !rotten[r][c+1]) {
                    count--;
                    rotten[r][c + 1] = true;
                    q.offer(new int[] { r, c + 1 });
                }
            }
        }
        return count == 0 ? ans : -1;
    }
}