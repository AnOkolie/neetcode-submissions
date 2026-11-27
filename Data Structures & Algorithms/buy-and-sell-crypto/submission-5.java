class Solution {
    public int maxProfit(int[] nums) {
        int max = 0;
        int n = nums.length;
        int l=0;
        int r=0;
        while(r<n){
            if(nums[l] <= nums[r]){
                max = Math.max(max,nums[r]-nums[l]);
            }else{
                l = r;
            }
            r++;
        }
        return max;
    }
}
