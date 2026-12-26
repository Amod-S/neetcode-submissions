class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }

        char[] sArr = s.toCharArray();
        char[] tArr = t.toCharArray();

        HashMap<Character, Integer> myMap = new HashMap<>();
        HashMap<Character, Integer> tMap = new HashMap<>();

        for (char ch : sArr) {
            if (myMap.containsKey(ch)) {
                myMap.replace(ch, (myMap.get(ch) + 1));
                continue;
            }
            myMap.putIfAbsent(ch, 1);
        }
        for (char ch : tArr) {
            if (tMap.containsKey(ch)) {
                tMap.replace(ch, (tMap.get(ch) + 1));
                continue;
            }
            tMap.putIfAbsent(ch, 1);
        }
        return myMap.equals(tMap);
    }
}
