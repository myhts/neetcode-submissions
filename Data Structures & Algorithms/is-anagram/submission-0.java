class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) {
            return false;
        }
        Map<Character, Integer> sMap = new HashMap<>();
        Map<Character, Integer> tMap = new HashMap<>();
        for(int i = 0; i < s.length(); i++) {
            Character sCharAtI = s.charAt(i);
            Character tCharAtI = t.charAt(i);
            sMap.put(sCharAtI, sMap.getOrDefault(sCharAtI, 0) + 1);
            tMap.put(tCharAtI, tMap.getOrDefault(tCharAtI, 0) + 1);
        }
        return sMap.equals(tMap);
    }
}
