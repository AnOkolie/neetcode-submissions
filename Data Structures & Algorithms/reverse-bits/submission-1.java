class Solution {
    public int reverseBits(int n) {
        int bits = 32-Integer.numberOfLeadingZeros(n);
        int mask = 1;
        int num = 0;
        for(int i=0; i<32; i++){
            num = num << 1;
            num |= (n >> i) & 1;
        }
        return num;
    }
}
