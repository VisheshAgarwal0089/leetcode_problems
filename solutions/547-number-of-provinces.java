class Solution {
    private void dfs(int [][]isConnected,boolean vis[],int cur,int n){
        for(int i=0;i<n;i++){
            if(isConnected[cur][i]==1 && !vis[i]){
                vis[i]=true;
                dfs(isConnected,vis,i,n);
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        int n=isConnected.length;
        boolean vis[]=new boolean[n];
        int count=0;
        for(int i=0;i<n;i++){
            if(!vis[i]){
                count++;
            dfs(isConnected,vis,i,n);
            }
        }
        return count;
    }
}