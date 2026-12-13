class Solution {
    public int maxRepeating(String s, String w) {
        int count=0;
        String word=w;
        while(true){
            if(s.indexOf(word)==-1){
                return count;
            }
            else{
                count++;
                word=word+w;
            }
        }
        
       
        
    }
}