class Solution {
    public String minWindow(String s, String t) {
        int minLen = Integer.MAX_VALUE;
        int start = 0;
        int missing = t.length();
        int l = 0;
        Map<Character, Integer> map = new HashMap<>();
        for (char c : t.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            map.put(c, map.getOrDefault(c, 0) - 1);
            if (map.containsKey(c) && map.get(c) >= 0) {
                missing--;
            }
            while (missing == 0) {
                int currMin = (i - l) + 1;
                minLen = Math.min(minLen, currMin);
                start = minLen == currMin ? l : start;
                char currL = s.charAt(l);
                map.put(currL, map.getOrDefault(currL, 0) + 1);
                if (map.containsKey(currL) && map.get(currL) > 0) {
                    missing++;
                }
                l++;
            }
        }
        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
    }
}
