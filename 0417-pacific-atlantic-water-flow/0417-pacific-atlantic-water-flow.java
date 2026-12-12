class Solution {
    void pac(int r, int c, int h[][], int m[][]) {
        int n = h.length;
        int m1 = h[0].length;
        m[r][c] = 1;
        int[] delrow = { -1, 0, 1, 0 };
        int[] delcol = { 0, 1, 0, -1 };
        for (int i = 0; i < 4; i++) {
            int r1 = r + delrow[i];
            int c1 = c + delcol[i];
            if ( r1 >= 0 && r1 < n && c1 >= 0 && c1 < m1 && m[r1][c1] == 0 && h[r1][c1] >= h[r][c]) {
                pac(r1, c1, h, m);

            }
        }

    }

    public List<List<Integer>> pacificAtlantic(int[][] heights) {

        int[] delrow = { -1, 0, 1, 0 };
        int n = heights.length;
        int m = heights[0].length;
        int[] delcol = { 0, 1, 0, -1 };
        int[][] markp = new int[n][m];
        int[][] marka = new int[n][m];
        
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (i == 0 || j == 0) {
                    pac(i, j, heights, markp);
                }
                if (i == n - 1 || j == m - 1) {
                    pac(i, j, heights, marka);
                }
                //put in fn

            }
        }

        List<List<Integer>> ans = new ArrayList<>();
        for (int i = 0; i < n; i++) {

            for (int j = 0; j < m; j++) {
                  List<Integer> t = new ArrayList<>();
                if (markp[i][j]==1 && marka[i][j]==1) {
                    t.add(i);
                    t.add(j);
                     ans.add(t);
                }
                
            }
           
        }

        return ans;

    }
}