class Solution {
    public int maximumUniqueSubarray(int[] nums) {
        int r = 0 , l =0 , count = 0, max =0 , sum =0 , n = nums.length;
      int [] f = new int [12226];

        while(r<n){
        f[nums[r]]++;
        sum += nums[r];
            while(f[nums[r]] > 1){
                 sum -= nums[l];
                  f[nums[l]]--;
                 l++;
            }
            max = Math.max(max , sum);
            r++;
    }

    return max;
    }
}