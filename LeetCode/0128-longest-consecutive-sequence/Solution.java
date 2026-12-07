class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length == 0) return 0;
        Set<Integer> set = new HashSet<>();
        for(int nu : nums)
        {
            set.add(nu);
        }
        int longest = 1;
        for(int num : set)
        {
            int curr = num;
            int cnt = 1;
            if(!set.contains(curr - 1))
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