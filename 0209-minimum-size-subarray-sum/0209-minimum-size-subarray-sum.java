class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int l =0 , r =0 , sum = 0 , n = nums.length , count = 0 , min = Integer.MAX_VALUE ;

         while(r<n){
            sum += nums[r];
            while(sum>=target){
                min = Math.min(r-l+1 ,min);
            
                sum -= nums[l++];
            }
         
            r++;
         }     
           return min==Integer.MAX_VALUE?0:min;
    }
}