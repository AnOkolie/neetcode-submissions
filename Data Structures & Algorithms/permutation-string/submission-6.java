class Solution {
    public boolean checkInclusion(String s1, String s2) {
        char[] s1Arr = s1.toCharArray();
        Arrays.sort(s1Arr);
        String s1Sorted = new String(s1Arr);
        int windowLen = s1.length();
        for(int i=0; i<=s2.length()-windowLen; i++){
            if(compare(s1Sorted,s2.substring(i,i+windowLen))){
                return true;
            }
        }
        return false;
    }
    private boolean compare(String s1,String s2){
        
        char[] s2Arr = s2.toCharArray();
        Arrays.sort(s2Arr);
        String s2Sorted = new String (s2Arr);
        for(int i=0; i<s1.length();i++){
            if(s1.charAt(i) != s2Sorted.charAt(i)){
                return false;
            }
        }
        return true;
    }
}
