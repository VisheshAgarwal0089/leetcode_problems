class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long prefixsum[]=new long[n];
        prefixsum[0]=nums[0];
        for(int i=1;i<n;i++){
            prefixsum[i]=prefixsum[i-1]+nums[i];
        }
        int minidx=Integer.MAX_VALUE;
        long ans=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            long avgleft=prefixsum[i]/(i+1);
            long avgright=(i == n-1) ? 0 :
                (prefixsum[n-1] - prefixsum[i]) / (n-i-1);;
            long res=Math.abs(avgright-avgleft);
            if(res<ans){
                ans=res;
                minidx=i;
            }
    }
    return minidx;
    }
}