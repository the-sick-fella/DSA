class Solution {
    public String kthDistinct(String[] arr, int k) {
        List<String> list = new ArrayList<>();
        Set<String> set = new HashSet<>();
        for (String s : arr) {
            if (set.contains(s))
                continue;
            if (list.contains(s)) {
                list.remove(s);
                set.add(s);
            } else {
                list.add(s);
            }
        }
        return list.size() < k ? "" : list.get(k - 1);
    }
}