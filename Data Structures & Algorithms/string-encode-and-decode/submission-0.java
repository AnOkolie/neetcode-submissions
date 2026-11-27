class Solution {
    private static Map<String,List<String>> map = new HashMap<>();
    private static int key;
    public String encode(List<String> strs) {
        String strKey = String.valueOf(key);
        map.put(strKey,strs);
        return strKey;
    }

    public List<String> decode(String str) {
        return map.get(str);
    }
}
