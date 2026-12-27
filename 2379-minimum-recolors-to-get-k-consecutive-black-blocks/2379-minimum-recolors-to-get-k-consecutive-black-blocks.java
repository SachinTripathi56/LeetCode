class Solution {
    public int minimumRecolors(String blocks, int k) {
        int l =0 , count = 0 , total = 0 ; 
        for(int i =0 ; i < k ; i++){
            if(blocks.charAt(i) == 'B'){
                count ++;
            }
        }
        int min = k - count ;
        HashMap<Character , Integer> mb = new HashMap<>();
        mb.put('B' , count);
        mb.put('W' , min);
        for(int i = k ; i < blocks.length() ; i++){
             mb.put(blocks.charAt(i) , mb.get(blocks.charAt(i)) + 1);
              mb.put(blocks.charAt(l) , mb.get(blocks.charAt(l)) - 1);
              l++;
              total = k - mb.get('B');
          
              min = Math.min(min , total) ;
        } 

        return min ; 
    }
}