class Solution {
    public int maximumUniqueSubarray(int[] nums) {
        int r = 0 , l =0 , count = 0, max =0 , sum =0 , n = nums.length;
        HashMap<Integer , Integer> mp = new HashMap<>();

        while(r<n){
        mp.put(nums[r], mp.getOrDefault(nums[r], 0) +1);
        sum += nums[r];
            while(mp.get(nums[r]) > 1){
                 sum -= nums[l];
                 mp.put(nums[l] , mp.get(nums[l]) - 1);
                 l++;
            }
            max = Math.max(max , sum);
            r++;
    }

    return max;
    }
}