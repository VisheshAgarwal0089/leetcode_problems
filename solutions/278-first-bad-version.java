/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int first=1;
        int last=n;
        int ans=Integer.MAX_VALUE;
        while(first<=last){
            int mid=first+(last-first)/2;
            if(isBadVersion(mid)){
                last=mid-1;
                ans=Math.min(mid,ans);
            }
            else{
                first=mid+1;
            }
        }
        return ans;
    }
}