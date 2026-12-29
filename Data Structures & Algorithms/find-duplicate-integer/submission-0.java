class Solution {
    public int findDuplicate(int[] nums) {
        int n = nums.length - 1;
    int duplicate = 0;
    int maxBits = 32 - Integer.numberOfLeadingZeros(n);

    for (int bit = 0; bit < maxBits; bit++) {
        int mask = 1 << bit;
        int arrayCount = 0;
        int expectedCount = 0;

        for (int num : nums) {
            if ((num & mask) != 0) arrayCount++;
        }
        for (int i = 1; i <= n; i++) {
            if ((i & mask) != 0) expectedCount++;
        }
        if (arrayCount > expectedCount) {
            duplicate |= mask;
        }
    }
    return duplicate;
    }
}


