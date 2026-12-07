class Solution {
    public int minimumBuckets(String hamsters) {
        int l=hamsters.length();
        int count=0;
        for(int i=0;i<l;i++){
            if(hamsters.charAt(i)=='H'){
                if(i+1<l && hamsters.charAt(i+1)=='.'){
                    ++count;
                    i=i+2;
                }
                else if(i-1>=0 && hamsters.charAt(i-1)=='.'){
                    ++count;
                }
                else{
                    return -1;
                }
            }
        }
        return count;
    }
}