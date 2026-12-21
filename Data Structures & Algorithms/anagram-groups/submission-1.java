
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        Map<String, List<String>> map = new HashMap<>();

        for (String word : strs) {

            int[] count = new int[26];

            for (int i = 0; i < word.length(); i++) {
                count[word.charAt(i) - 'a']++;
            }

            String key = Arrays.toString(count);

            if (map.containsKey(key)) {
                map.get(key).add(word);
            }
            else {
                map.put(key, new ArrayList<>());
                map.get(key).add(word);
            }
        }

        List<List<String>> result = new ArrayList<>();

        for (List<String> val : map.values()) {
            result.add(val);
        }

        return result;
    }
}
