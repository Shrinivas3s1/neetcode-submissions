class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for (String word : strs) {
            // 1. Convert string to char array and sort it
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            
            // 2. Convert sorted char array back to String to use as the Map key
            String key = new String(chars);

            // 3. Group the original word under this key
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
        }

        // Return all grouped lists
        return new ArrayList<>(map.values());
    }
}
