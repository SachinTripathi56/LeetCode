class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int l = 0 , count =0 , n = arr.length  , ans = 0;
        for(int i =0 ; i < k ; i++){
            count += arr[i]; 
        }
        if((count/k)>=threshold){
            ans++;
        }
        for(int i = k ; i < n ; i++){
            count += arr[i] - arr[l++];
            if((count/k)>=threshold){
                ans++;
            }
        }
          return ans;
    }
}