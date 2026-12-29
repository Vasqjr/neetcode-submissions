class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for(int i = 0; i < strs.length; i++){
            String key = sortString(strs[i]);
            if(!map.containsKey(key)){
                List<String> innerList = new ArrayList<>();
                innerList.add(strs[i]);

                map.put(key, innerList);
            } else {
                map.get(key).add(strs[i]);
            }
        }

        return new ArrayList<List<String>>(map.values());
    }

    public static String sortString(String str) {
        char[] chars = str.toCharArray();
        Arrays.sort(chars);
        return new String(chars);
    }
}
