class Solution {
    public void solve(char[][] board) {
        int m = board.length, n = board[0].length;
        boolean[] vis = new boolean[m * n];
        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < m; i++) {
            if (board[i][0] == 'O') {
                vis[i * n] = true;
                q.offer(i * n);
            }
            if (board[i][n - 1] == 'O') {
                vis[(i * n) + n - 1] = true;
                q.offer((i * n) + n - 1);
            }
        }

        for (int j = 1; j < n - 1; j++) {
            if (board[0][j] == 'O') {
                vis[j] = true;
                q.offer(j);
            }
            if (board[m - 1][j] == 'O') {
                vis[(m - 1) * n + j] = true;
                q.offer((m - 1) * n + j);
            }
        }

        bfs(board, vis, q);

        for (int i = 1; i < m - 1; i++) {
            for (int j = 1; j < n - 1; j++) {
                if (board[i][j] == 'O' && !vis[n * i + j])
                    board[i][j] = 'X';
            }
        }
    }

    void bfs(char[][] grid, boolean[] vis, Queue<Integer> q) {
        int m = grid.length, n = grid[0].length;
        while (!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                int idx = q.poll();
                int r = idx / n, c = idx % n;

                if (r > 0 && !vis[idx - n] && grid[r - 1][c] == 'O') {
                    vis[idx - n] = true;
                    q.offer(idx - n);
                }

                if (c > 0 && !vis[idx - 1] && grid[r][c - 1] == 'O') {
                    vis[idx - 1] = true;
                    q.offer(idx - 1);
                }

                if (r < m - 1 && !vis[idx + n] && grid[r + 1][c] == 'O') {
                    vis[idx + n] = true;
                    q.offer(idx + n);
                }

                if (c < n - 1 && !vis[idx + 1] && grid[r][c + 1] == 'O') {
                    vis[idx + 1] = true;
                    q.offer(idx + 1);
                }
            }
        }
    }
}