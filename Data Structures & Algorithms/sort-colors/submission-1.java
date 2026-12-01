class Solution {
    public void sortColors(int[] nums) {
        int redCount = 0;
        int whiteCount = 0;
        int blueCount = 0;

        for(int num : nums){
            if(num == 0)redCount++;
            if(num == 1)whiteCount++;
            if(num == 2)blueCount++;
        }
        int i=0;
        while(redCount > 0){
            nums[i++] = 0;
            redCount--;
        }
        while(whiteCount > 0){
            nums[i++] = 1;
            whiteCount--;
        }
        while(blueCount > 0){
            nums[i++] = 2;
            blueCount--;
        }
    }
}