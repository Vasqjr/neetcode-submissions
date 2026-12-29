class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        if(strs.length == 1){
            List<List<String>> outerList = new ArrayList<>();
            List<String> innerList = new ArrayList<>();
            innerList.add(strs[0]);
            outerList.add(innerList);
            
            return outerList;
        }

        Map<String, List<String>> map = new HashMap<>();

        for(int i = 0; i < strs.length; i++){
            if(!map.containsKey(sortString(strs[i]))){
                List<String> innerList = new ArrayList<>();
                innerList.add(strs[i]);

                map.put(sortString(strs[i]), innerList);
            } else {
                map.get(sortString(strs[i])).add(strs[i]);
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
