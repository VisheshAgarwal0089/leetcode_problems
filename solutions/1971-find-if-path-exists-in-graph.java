class Solution {
    private boolean dfs(Map<Integer,List<Integer>>graph,boolean vis[],int src,int des,int n){
        if(src==des){
            return true;
        }
        vis[src]=true;
        for(int neighbour:graph.get(src)){
            if(!vis[neighbour]){
                if(dfs(graph,vis,neighbour,des,n)){
                    return true;
                }
            }
        }
        return false;
    }
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        Map<Integer,List<Integer>> graph=new HashMap<>();
        for(int i = 0; i < n; i++)
            graph.put(i, new ArrayList<>());
        for(int edge[]:edges){
            int u=edge[0];
            int v=edge[1];
            graph.computeIfAbsent(u,value->new ArrayList<>()).add(v);
            graph.computeIfAbsent(v,value->new ArrayList<>()).add(u);
        }
        boolean vis[]=new boolean[n];
        return dfs(graph,vis,source,destination,n);
    }
}