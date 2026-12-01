class Solution {

    int dfs(int r, int c, int vis[][], int[][] grid, int n, int m) {
        vis[r][c] = 1;
        int co = 1;
        int[] delrow = { -1, 0, 1, 0 };
        int[] delcol = { 0, 1, 0, -1 };

        for (int i = 0; i < 4; i++) {
            int nr = r + delrow[i];
            int nc = c + delcol[i];

            if (nr < n && nr >= 0 && nc < m && nc >= 0 && grid[nr][nc] == 1 && vis[nr][nc] == 0) {
                co += dfs(nr, nc, vis, grid, n, m);
            }
        }
        return co;
    }

    public int maxAreaOfIsland(int[][] grid) {

        int n = grid.length;
        int m = grid[0].length;
        int vis[][] = new int[n][m];
        int max = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (vis[i][j] == 0 && grid[i][j] == 1) {
                    max = Math.max(max, dfs(i, j, vis, grid, n, m));
                }
            }
        }
        return max;

    }
}