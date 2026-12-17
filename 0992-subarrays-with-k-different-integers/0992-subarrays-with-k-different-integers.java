class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return (checkmost(nums, k) - checkmost(nums , k-1));
    }

    int checkmost(int [] nums , int k ){
        if(k<1){
            return 0 ;
        }
        int [] map = new int[nums.length +1]; 
        int r = 0 , l = 0 , count = 0 , max = 0, N = nums.length;
        while(r<N){
           if(map[nums[r]]++ == 0) max++;
            while(max>k){
             
               if(--map[nums[l]] == 0) max-- ;

                l++ ; 
            }
            count += r-l +1;
            r++;
        }
        return count;
    }
}