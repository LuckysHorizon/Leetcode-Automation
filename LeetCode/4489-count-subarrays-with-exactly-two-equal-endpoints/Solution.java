class Solution {
    public int countSubarrays(int[] nums) {
        int cnt = 0;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int num : nums)
        {
            int freq = map.getOrDefault(num,0);
            if(freq > 0) cnt++;
            map.put(num,freq + 1);
        }
        return cnt;
    }
}