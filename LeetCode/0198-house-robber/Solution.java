class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if(n==1) return nums[0];

        int prev2 = 0, prev1 = 0;
        for(int i=0;i<n;i++)
        {
            int rob = nums[i]+prev2;
            int curr = Math.max(rob,prev1);
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }
}