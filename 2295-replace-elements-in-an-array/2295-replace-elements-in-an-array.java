class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map1 = new HashMap<>();
        Map<Integer, Integer> map2 = new HashMap<>();
        for(int r[] : operations){
            if(map2.containsKey(r[0])){
                int source = map2.get(r[0]);
                map1.put(source, r[1]);
                map2.put(r[1], source);
                map2.remove(r[0]);
            } else{
                map1.put(r[0], r[1]);
                map2.put(r[1], r[0]);
            }
        }

        for(int i = 0; i<nums.length; i++){
            if(map1.containsKey(nums[i])) nums[i] = map1.get(nums[i]);
        }
        return nums;
    }
}