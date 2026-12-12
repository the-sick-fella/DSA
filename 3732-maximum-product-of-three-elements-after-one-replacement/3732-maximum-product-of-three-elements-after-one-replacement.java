class Solution {
    public long maxProduct(int[] nums) {
        int m1 = Integer.MIN_VALUE;
        int m2 = Integer.MIN_VALUE;
        for(int num : nums){
            if(Math.abs(num) > m1){
                m2 = m1;
                m1 = Math.abs(num);
            } else if (Math.abs(num) > m2){
                m2 = Math.abs(num);
            }
        }
        return (long)m1 * m2 * 100000;
    }
}