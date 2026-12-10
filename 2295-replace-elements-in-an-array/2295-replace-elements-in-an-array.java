class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int [] map = new int[1000001];
        Arrays.fill(map, -1);
        for(int i = 0; i<nums.length; i++){
            map[nums[i]] = i;
        }

        for(int r[]: operations){
            int oldVal = r[0];
            int newVal = r[1];
            int idx = map[oldVal];

            nums[idx] = newVal;
            map[oldVal] = -1;
            map[newVal] = idx;
        }
        return nums;
    }
}