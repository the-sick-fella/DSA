class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int j = 0, n = s.length();
        for (String str : words) {
            if(j == n) return true;
            int len = str.length();
            if (n - j < len)
                return false;

            if (!str.equals(s.substring(j, j + len)))
                return false;

            j += len;
        }
        return j == n;
    }
}