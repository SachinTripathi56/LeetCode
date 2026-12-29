class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int l =0 , r =0 , count = 0 , k = s1.length() , n = s2.length();
        boolean ans = false;  
      int [] fre1 = new int[26];
      int [] fre2 = new int[26];

      for(int i =0; i < k ; i++){
        fre1[s1.charAt(i)-'a']++;  
      }

      while(r<n){
        fre2[s2.charAt(r)-'a']++;
        while(r-l+1>k){
            fre2[s2.charAt(l)-'a']--;
            l++;
        }
     ans =   Arrays.equals(fre1 , fre2);
     if(ans){
         return true ;
     }
      r++;
      }
return ans ; 
    }
}