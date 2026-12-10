class Solution {
    public int[] buildArray(int[] nums) {
        int n = nums.length;
        // int[] arr = new int[n];
        for(int i = 0; i < n; i++){
             int oldv = nums[nums[i]] % n;
             nums[i] = nums[i] + oldv * n;
        }
        for(int i = 0; i< n; i++){
            nums[i] = nums[i] / n;
        }
        return nums;
    }
}