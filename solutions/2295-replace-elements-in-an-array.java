class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        // HashMap<Integer, Integer> map = new HashMap<>();
        // int n = operations.length;
        // int count = 0;
        // for (int i = 0; i < n; i++) {
        //     map.put(operations[i][0], operations[i][1]);
        // }
        // while (count <= n) {
        //     for (int i = 0; i < nums.length; i++) {
        //         if(count==n){
        //             return nums;
        //         }
        //         if (map.containsKey(nums[i])) {
        //             nums[i] = map.get(nums[i]);
        //             count++;
        //         } else {
        //             continue;
        //         }
        //     }
        // }
        // return nums;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int i=0;i<operations.length;i++){
            int oldval=operations[i][0];
            int newval=operations[i][1];
            int idx=map.get(oldval);
            nums[idx]=newval;
            map.remove(oldval);
            map.put(newval,idx);
        }
        return nums;
    }
}