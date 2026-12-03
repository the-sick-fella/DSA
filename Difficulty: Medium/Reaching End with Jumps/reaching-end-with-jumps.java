class Solution {
  public boolean canReach(int[] nums) {
    int target = nums.length - 1;
    for (int i = target - 1; i >= 0; i--) {
      if (i + nums[i] >= target)
        target = i;
    }
    return target == 0;
  }
}