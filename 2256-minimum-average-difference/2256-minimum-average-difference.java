class Solution {
    public int minimumAverageDifference(int[] nums) {
        long rsum = 0, lsum = 0,  min = Integer.MAX_VALUE;
        int ans = -1;
        for (int num : nums)
            rsum += num;
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            rsum -= nums[i];
            lsum += nums[i];
            long diff = Integer.MAX_VALUE;
            if(i == n-1) diff = lsum/(i+1);
            else diff = Math.abs(lsum / (i + 1) - rsum / (n - 1 - i));
            if (diff < min) {
                ans = i;
                min = diff;
            }
        }
        return ans;
    }
}