class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return (checkmost(nums, k) - checkmost(nums , k-1));
    }

    int checkmost(int [] nums , int k ){
        if(k<1){
            return 0 ;
        }
        HashMap<Integer,Integer> mp = new HashMap<>();
        int r = 0 , l = 0 , count = 0 , N = nums.length;
        while(r<N){
            mp.put(nums[r] , mp.getOrDefault(nums[r], 0)+1);

            while(mp.size()>k){
             
                mp.put(nums[l], mp.get(nums[l]) -1);

                if(mp.get(nums[l]) == 0){
                    mp.remove(nums[l]);
                }

                l++ ; 
            }
            count += r-l +1;
            r++;
        }
        return count;
    }
}