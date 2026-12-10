class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i<nums.length; i++){
            map.put(nums[i], i);
        }

        for(int r[]: operations){
            int val = r[0];
            int idx = map.get(val);

            nums[idx] = r[1];
            map.remove(val);
            map.put(r[1], idx);
        }
        return nums;
    }
}