class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int r =0 , l = 0 , n = nums.length;
        double total = 0 , max = - Integer.MAX_VALUE ; 
        while (r<n){
            total += nums[r];
            if(r-l+1 == k){
                max = Math.max(total/k, max);
                total= total - nums[l];
                l++;
            }
            r++;
        } 
        return max; 
    }
}