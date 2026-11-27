class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l = 0;
        int r=0;
        int n=s.length();
        Set<Character> seen = new HashSet<>();
        int max = Integer.MIN_VALUE;
        while(r<n){
            char c = s.charAt(r);
            while(seen.contains(c)){
                seen.remove(s.charAt(l++));
            }
            seen.add(s.charAt(r));
            int strLen = (r-l)+1;
            max = Math.max(strLen,max);
            r++;
        }
        return max == Integer.MIN_VALUE ? 0 :max;
    }
}
