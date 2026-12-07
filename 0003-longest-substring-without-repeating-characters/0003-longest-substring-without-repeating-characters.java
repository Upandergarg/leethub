class Solution {
    public int lengthOfLongestSubstring(String s) {
           HashMap<Character, Integer> mp= new HashMap<>();
        int m = 0;
        int st = 0;
        for (int end = 0; end < s.length(); end++) {
            mp.put(s.charAt(end),mp.getOrDefault(s.charAt(end),0)+1);
            while (mp.get(s.charAt(end))> 1) {
                mp.put(s.charAt(st),mp.getOrDefault(s.charAt(st),0)-1);
                st++;
            }

            m = Math.max(m, end - st + 1);
        }
        return m;
    }
}