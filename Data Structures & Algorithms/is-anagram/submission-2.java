class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) { return false; }

        Map<Character, Integer> mapS = new HashMap<>();
        Map<Character, Integer> mapT = new HashMap<>();

        for(int i = 0; i < s.length(); i++){
            if(!mapS.containsKey(s.charAt(i))){
                mapS.put(s.charAt(i), 1);
            }
            if(!mapT.containsKey(t.charAt(i))){
                mapT.put(t.charAt(i), 1);
            }

            mapS.computeIfPresent(s.charAt(i), (key, value) -> value + 1);
            mapT.computeIfPresent(t.charAt(i), (key, value) -> value + 1);
        }

        return mapS.equals(mapT);
    }
}
