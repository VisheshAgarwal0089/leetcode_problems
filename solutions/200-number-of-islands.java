class Solution {
    private void dfs(char grid[][], boolean vis[][], int i, int j, int m, int n) {
        vis[i][j] = true;
        int dir[][]={{0,1},{0,-1},{1,0},{-1,0}};
        for(int k=0;k<4;k++){
            int newi=i+dir[k][0];
            int newj=j+dir[k][1];
            if(newi<m && newi>=0 && newj<n && newj>=0 && grid[newi][newj]=='1'&& !vis[newi][newj]){
                dfs(grid,vis,newi,newj,m,n);
            }
        }
    }

    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean vis[][] = new boolean[m][n];
        int count = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (!vis[i][j] && grid[i][j] == '1') {
                    count++;
                    dfs(grid, vis, i, j, m, n);
                }
            }
        }
        return count;
    }
}