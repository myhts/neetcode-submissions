class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> store = new HashMap<>();

        for(int i = 0; i < strs.length; i++) {
            String sortedLabel = sortTheStringCharacters(strs[i]);
            store.computeIfAbsent(sortedLabel, unused -> new ArrayList<>()).add(strs[i]);
        }
        return new ArrayList<>(store.values());
    }

    private String sortTheStringCharacters(String input) {
        char[] chars = input.toCharArray();
        Arrays.sort(chars);
        return new String(chars);
    }
}
