class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        // ArrayList<Integer> li = new ArrayList<>();
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        int n = nums1.length;
        int m = nums2.length;
        int l = 0; 
        int r = 0;
        Set<Integer> ans = new HashSet<>();
        while(l < n && r < m){
            if(nums1[l] == nums2[r]){
                ans.add(nums1[l]);
            l++;
            r++;
            }
            else if(nums1[l] < nums2[r]){
                l++;
            }
            else{
                r++;
            }
        }
        int[] arr = new int[ans.size()];
        int a = 0;
        for(int num : ans){
           arr[a++] = num;
        }
        
        return arr;
    }
}