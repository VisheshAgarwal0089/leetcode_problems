class Solution {
    private void dfs(int image[][],int sr,int sc,int newcolor,int color){
        if(image[sr][sc]==newcolor){
            image[sr][sc]=color;
            if(sr>=1){
                dfs(image,sr-1,sc,newcolor,color);
            }
            if(sc>=1){
                dfs(image,sr,sc-1,newcolor,color);
            }
            if(sr+1<image.length){
                dfs(image,sr+1,sc,newcolor,color);
            }
            if(sc+1<image[0].length){
                dfs(image,sr,sc+1,newcolor,color);
            }
        }
    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int newcolor=image[sr][sc];
        if(newcolor!=color){
            dfs(image,sr,sc,newcolor,color);
        }
        return image;
    }
}