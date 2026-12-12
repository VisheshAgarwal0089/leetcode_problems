class Solution {
    public long maxProduct(int[] nums) {
        int l = nums.length;
        // Arrays.sort(nums);
        // long product = 1;
        // int i = 0;
        // int count = 0;
        // while (count < 2) {
        //     if (Math.abs(nums[i]) > nums[l]) {
        //         product *= Math.abs(nums[i]);
        //         i++;
        //     } else {
        //         product *= Math.abs(nums[l]);
        //         l--;
        //     }
        //     count++;
        // }
        // return product * 100000;
        long max1=0;
        long max2=0;
        for(int i=0;i<l;i++){
            int x=Math.abs(nums[i]);
            if(x>=max1){
                max2=max1;
                max1=x;
            }
            else if(max2<x && x!=max1){
                max2=x;
            }
            // else if(x>max2 && x<max1){
            //     max2=nums[i];
            // }
            // else{
            //     continue;
            // }
        }
        return max2*max1*100000;
    }
}