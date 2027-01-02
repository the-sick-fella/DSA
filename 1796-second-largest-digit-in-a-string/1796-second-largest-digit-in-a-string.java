class Solution {
    public int secondHighest(String s) {
        int m1 = -1, m2 = -1;
        Set<Integer> set = new HashSet<>();
        for (char c : s.toCharArray()) {
            int curr = c - '0';
            if (!set.contains(curr) && curr >= 0 && curr <= 9) {
                if (curr > m1) {
                    m2 = m1;
                    m1 = curr;
                } else if (curr > m2)
                    m2 = curr;
                set.add(curr);
            }
        }
        return m2;
    }
}