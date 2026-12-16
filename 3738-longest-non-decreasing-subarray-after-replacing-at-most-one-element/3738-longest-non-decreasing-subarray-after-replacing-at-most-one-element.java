class Solution {
    public int longestSubarray(int[] nums) {
        int ans = 1, i = 0, prev = nums[0], idx = -1;
        for (int j = 1; j < nums.length; j++) {
            if (nums[j] >= prev) {
                prev = nums[j];
            } else {
                if (idx == -1) {
                    idx = j;
                    prev = nums[j-1];
                } else {
                    i = idx;
                    j = idx;
                    prev = nums[i];
                    idx = -1;
                }
            }
            ans = Math.max(ans, j - i + 1);
        }
        idx = -1;
        i = nums.length - 1;
        prev = nums[i];
        for (int j = i-1; j >= 0; j--) {
            if (nums[j] <= prev) {
                prev = nums[j];
            } else {
                if (idx == -1) {
                    idx = j;
                    prev = nums[j+1];
                } else {
                    i = idx;
                    j = idx;
                    prev = nums[i];
                    idx = -1;
                }
            }
            ans = Math.max(ans, i - j + 1);
        }
        return ans;
    }
}