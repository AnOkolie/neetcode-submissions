class Solution {
    public int missingNumber(int[] nums) {
        int actual = 0; 
        int expected = 0;
        for(int num : nums){
            actual += num;
        }
        for(int i=0; i<=nums.length; i++){
            expected += i;
        }
        return expected - actual;
    }
}
