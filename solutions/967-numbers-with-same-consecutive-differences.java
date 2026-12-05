class Solution {
    private void dfs(List<Integer> res,int num,int n,int k){
        if(n==0){
            res.add(num);
            return;
        }
        int lastdigit=num%10;
        if(lastdigit+k<=9)dfs(res,num*10+lastdigit+k,n-1,k);
        if(lastdigit-k>=0 && k!=0)dfs(res,num*10+lastdigit-k,n-1,k);
    }
    public int[] numsSameConsecDiff(int n, int k) {
        List<Integer> list=new ArrayList<>();
        for(int i=1;i<=9;i++){
            dfs(list,i,n-1,k);
        }
        int result[]=new int[list.size()];
        for(int i=0;i<list.size();i++){
            result[i]=list.get(i);
        }
        return result;
    }
}