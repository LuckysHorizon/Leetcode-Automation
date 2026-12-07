class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        if (n == 0) return 0;
        Set<Integer> set = new HashSet<>();
        for(int nu : nums)
            set.add(nu);
        int longest = 1;
        for(int x : set)
        {
            int curr = x;
            int cnt = 1;
            if(!set.contains(x - 1))
            {
                while(set.contains(curr + 1))
                {
                    cnt++;
                    curr++;
                }
            }
            longest = Math.max(longest,cnt);
        }
        return longest;
    }
}