class Solution {
    public long countPairs(int[] nums, int d) {
        Map<Integer, List<Integer>> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int n = nums[i];
            int sum = 0;
            while (n > 0) {
                sum += n % 10;
                n /= 10;
            }
            map.putIfAbsent(sum, new ArrayList<>());
            map.get(sum).add(i);
        }

        long count = 0;
        for (List<Integer> list : map.values()) {
            int n = list.size();
            int i = 0;
            int j = 1;
            while (i < list.size() - 1 && j<n) {
                if (list.get(j) - list.get(i) >= d) {
                    count += n - j;
                    i++;
                } else {
                    j++;
                }
            }
        }

        return count;
    }
}