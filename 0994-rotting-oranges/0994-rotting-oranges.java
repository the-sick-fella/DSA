class Solution {
    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        Queue<Integer> q = new ArrayDeque<>();
        boolean rotten[] = new boolean[m * n];
        int count = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 2) {
                    q.offer(n * i + j);
                    rotten[n * i + j] = true;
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
                int idx = q.poll();
                int r = idx / n;
                int c = idx % n;
                if (r > 0 && grid[r - 1][c] == 1 && !rotten[n * (r - 1) + c]) {
                    count--;
                    rotten[n * (r - 1) + c] = true;
                    q.offer(n * (r - 1) + c);
                }
                if (c > 0 && grid[r][c - 1] == 1 && !rotten[n * r + c - 1]) {
                    count--;
                    rotten[n * r + c - 1] = true;
                    q.offer(n * r + c - 1);
                }
                if (r < m - 1 && grid[r + 1][c] == 1 && !rotten[n * (r + 1) + c]) {
                    count--;
                    rotten[n * (r + 1) + c] = true;
                    q.offer(n * (r + 1) + c);
                }
                if (c < n - 1 && grid[r][c + 1] == 1 && !rotten[n * r + c + 1]) {
                    count--;
                    rotten[n * r + c + 1] = true;
                    q.offer(n * r + c + 1);
                }
            }
        }
        return count == 0 ? ans : -1;
    }
}