class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int n = nums.length;
        int cs = nums[0] + nums[1] + nums[2];
        for(int i = 0; i < n - 2; i++){
            int l = i + 1;
            int r = n - 1;
            while(l < r){
                int crs = nums[i] + nums[l] + nums[r];
                if(crs == target) {
                    return crs;
                }
                if(Math.abs(target - crs) < Math.abs(target - cs)){
                    cs = crs;
                }

                if(crs < target){
                    l++;
                }else{
                    r--;
                }
            }
        }

       return cs;


    }
}