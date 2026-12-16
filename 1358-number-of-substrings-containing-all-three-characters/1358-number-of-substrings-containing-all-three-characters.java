class Solution {
    public int numberOfSubstrings(String s) {
        int l =0 , r =0 , total = 0 ,  N = s.length();
        int [] count = new int[3];
        
        for(r =  0 ; r<N; r++){
             count[s.charAt(r) - 'a']++;

             while(count[0] > 0 && count[1] > 0 && count[2]>0){

                total += N - r ;
                count[s.charAt(l) - 'a']--;
                l++;
             }
        }
        return total ;
    }
}