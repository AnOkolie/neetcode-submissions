class Solution {
    public int findDuplicate(int[] nums) {
        int n = nums.length;
        int maxBits = 32-Integer.numberOfLeadingZeros(n);

        int mask = 0;
        int duplicate = 0;

        for(int i=0; i<maxBits; i++){
            mask = 1 << i;
            int arrayCount = 0;
            for(int num: nums){
                if((num & mask) != 0) arrayCount++;
            }
            int expectedCount = 0;
            for(int j=1; j<n; j++){
                if((j & mask) != 0) expectedCount++;
            }

            if(arrayCount > expectedCount){
                duplicate |= mask;
            }
        }
        return duplicate;
    }
}
