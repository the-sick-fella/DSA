class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        Map<Character, Set<Character>> map = new HashMap<>();
        for(char [] row : mappings){
            char c = row[0];
            map.putIfAbsent(c, new HashSet<>());
            map.get(c).add(row[1]);
        }
        
        for(char c : sub.toCharArray()){
            map.putIfAbsent(c, new HashSet<>());
            map.get(c).add(c);
        }

        Set<Character> set = map.get(sub.charAt(0));
        for(int i = 0; i<=s.length()-sub.length(); i++){
            if(set.contains(s.charAt(i))){
                if(check(s, sub, map, i, 0)) return true;
            }
        }
        return false;
    }

    boolean check(String s, String sub, Map<Character, Set<Character>> map, int i, int j){
        if(j == sub.length()) return true;

        Set<Character> set = map.get(sub.charAt(j));
        if(!set.contains(s.charAt(i))) return false;
        return check(s, sub, map, i+1, j+1);
    }
}