class Solution {
    public int findFinalValue(int[] nums, int original) {
        int n = nums.length;
        Arrays.sort(nums);
       while(true){
        int l = 0;
        int r = n - 1;
        boolean found = false;

        while(l <= r){
            int mid = l + (r - l) / 2;
            if(nums[mid] == original){
                original *= 2;
                found = true;
                break;
            }else if(nums[mid] > original){
                r = mid - 1;
            }else{
                l = mid + 1;
            }
        }
        if(!found){
            break;
        }
       }
        return original;
    }
}