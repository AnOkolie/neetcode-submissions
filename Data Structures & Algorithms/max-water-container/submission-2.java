class Solution {
    public int maxArea(int[] heights) {
        int l = 0;
        int r = heights.length-1;
        int max = Integer.MIN_VALUE;
        while(l<r){
            int minHeight = Math.min(heights[l],heights[r]);
            int area = minHeight*(r-l);
            max = Math.max(area,max);
            if(heights[l] < heights[r]){
                l++;
            }else{
                r--;
            }
        }
        return max;
    }
}
