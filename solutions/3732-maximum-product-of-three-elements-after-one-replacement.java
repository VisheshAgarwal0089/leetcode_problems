class Solution {
    public long maxProduct(int[] nums) {
        int l = nums.length - 1;
        Arrays.sort(nums);
        long product = 1;
        int i = 0;
        int count = 0;
        while (count < 2) {
            if (Math.abs(nums[i]) > nums[l]) {
                product *= Math.abs(nums[i]);
                i++;
            } else {
                product *= Math.abs(nums[l]);
                l--;
            }
            count++;
        }
        return product * 100000;
    }
}