class Solution {
    private String generateKey(String s) {
        int[] arr = new int[26];

        for(char c : s.toCharArray()) {
            arr[c - 'a']++;
        }

        return Arrays.toString(arr);
    }
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for(String s :  strs) {
            String key = generateKey(s);

            map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }

        return new ArrayList<>(map.values());
    }
}