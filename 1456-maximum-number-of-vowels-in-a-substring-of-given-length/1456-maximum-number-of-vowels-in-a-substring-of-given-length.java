class Solution {
    public int maxVowels(String s, int k) {
        int l =0 , vcount  =0 , max =0 , n = s.length();
        for(int i =0 ; i <k ; i++){
            if(s.charAt(i) == 'a' || s.charAt(i) == 'e' || s.charAt(i) == 'i' || s.charAt(i) == 'o' || s.charAt(i) == 'u' ){
                vcount ++;
            }
        }
        max = vcount;
        for(int i =k; i < n ; i++){
             if(s.charAt(i) == 'a' || s.charAt(i) == 'e' || s.charAt(i) == 'i' || s.charAt(i) == 'o' || s.charAt(i) == 'u' ){
                vcount++;
             }
             
              if(s.charAt(l) == 'a' || s.charAt(l) == 'e' || s.charAt(l) == 'i' || s.charAt(l) == 'o' || s.charAt(l) == 'u' ){
                vcount--;
              }
              l++;
              max = Math.max(max , vcount);
        }

        return max;
    }
}