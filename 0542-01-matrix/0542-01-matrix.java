class Solution {
    class tuple{
    int row;
    int col;
    int steps;
    tuple(int row,int col, int steps){
        this.row=row;
        this.col=col;
        this.steps=steps;
    }
    }
    public int[][] updateMatrix(int[][] grid) {
         Queue<tuple> q= new LinkedList<>();
        int n= grid.length;
        int m=grid[0].length;
        int vis[][]= new int[n][m];
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(grid[i][j]==0){
                    q.add(new tuple(i,j,0));
                    vis[i][j]=1;
                }
                
                else vis[i][j]=0;
            }
        }
        int ans[][]= new int[n][m];
        int [] delrow= {-1,0,1,0};
        int [] delcol= {0,1,0,-1};  
        
         while(!q.isEmpty()){
            tuple t= q.poll();
            int row=t.row;
            int col=t.col;
            int steps=t.steps;
            
            ans[row][col]=steps;
            for(int i=0; i<4; i++){
                int nrow= row+delrow[i];
                int ncol= col+delcol[i];
                
                if(nrow>=0 && nrow<n && ncol>=0 && ncol<m &&vis[nrow][ncol]==0 && grid[nrow][ncol]==1){
                  
                   vis[nrow][ncol] = 1;
                    q.add(new tuple(nrow,ncol,steps+1));
                   
                }
            }
            
        }
      return ans;

    }
}