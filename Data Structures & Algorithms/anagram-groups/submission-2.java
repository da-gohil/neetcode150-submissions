class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        if (strs == null || strs.length < 1) {
            return new ArrayList<>();
        }
        // step 01: str to char Array
        Map<String,List<String>> map = new HashMap<>();

        // traverse each string
        for (String str : strs) {
            char[] charArray = str.toCharArray();
            Arrays.sort(charArray); 
            String key = new String(charArray);

            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }
            map.get(key).add(str);
        }
        return new ArrayList<>(map.values());
    }
}
