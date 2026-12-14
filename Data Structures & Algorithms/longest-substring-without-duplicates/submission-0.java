class Solution {
    // Input: s = "pwwkew"
    // 
    public int lengthOfLongestSubstring(String s) {
        Set<Character> storedSet = new HashSet<>();
        int left = 0;
        int max = 0;
        for(int i = 0; i < s.length(); i++) {
            while(storedSet.contains(s.charAt(i))) {
                storedSet.remove(s.charAt(left));
                left++;
            }
            storedSet.add(s.charAt(i));
            max = Math.max(max, i - left + 1);
        }
        return max;
    }
}
