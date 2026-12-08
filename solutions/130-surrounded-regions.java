class Solution {
    private void dfs(char board[][],int r,int c,int m,int n){
        board[r][c]='V';
        int dir[][]={{0,-1},{0,1},{-1,0},{1,0}};
        for(int k=0;k<4;k++){
            int newr=r+dir[k][0];
            int newc=c+dir[k][1];
            if(newr>=0 && newr<m &&newc<n &&newc>=0 && board[newr][newc]=='O')dfs(board,newr,newc,m,n);
        }
    }
    public void solve(char[][] board) {
        int m=board.length;
        int n=board[0].length;
        for(int j=0;j<n;j++){
            if(board[0][j]=='O')dfs(board,0,j,m,n);
            if(board[m-1][j]=='O')dfs(board,m-1,j,m,n);
        }
        for(int i=0;i<m;i++){
            if(board[i][0]=='O')dfs(board,i,0,m,n);
            if(board[i][n-1]=='O')dfs(board,i,n-1,m,n);
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(board[i][j]=='V')board[i][j]='O';
                else if(board[i][j]=='O')board[i][j]='X';
                else continue;
            }
        }
        // return board;
    }
}