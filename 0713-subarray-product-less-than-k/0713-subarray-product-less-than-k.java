class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        if(k==1){
            return 0;
        }
        int l =0 , r =0 , count =0 , max = 0 , product = 1, n = nums.length ;

        while(r<n){
              product *= nums[r];
              while(product>=k ){
                product /= nums[l];
                l++;
                if(l==n){
                    return count; 
                }
              }
              count += r-l+1;
              r++;
        }
        return count;
    }
}