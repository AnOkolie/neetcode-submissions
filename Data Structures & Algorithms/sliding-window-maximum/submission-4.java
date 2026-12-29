class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int newLen = (n-k)+1;
        int[] arr = new int[newLen];
        int []indices = new int[newLen];
        int index = 0;
        Arrays.fill(arr,Integer.MIN_VALUE);

        for(int i=0; i<k; i++){
            arr[index] = Math.max(arr[index],nums[i]);
            indices[index] = arr[index]==nums[i] ? i : indices[index];
        }
        index++;
        for(int i=1; i<=n-k; i++){
            if(indices[index-1] >= i){
                int newInd = (i+k)-1;
                arr[index] = Math.max(arr[index-1],nums[newInd]);
                indices[index] = arr[index]==nums[newInd] ? newInd : indices[index-1];
            }else{
                int j = i;
                while(j < i+k){
                   arr[index] = Math.max(arr[index],nums[j]);
                   indices[index] = arr[index]==nums[j] ? j : indices[index];
                   j++;
                }
            }
            index++;
        }
        return arr;
    }
}
