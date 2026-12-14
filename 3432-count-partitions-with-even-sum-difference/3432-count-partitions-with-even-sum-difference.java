class Solution {
    public int countPartitions(int[] arr) {
        int sum=0;
        for(int i:arr){
            sum+=i;
        }
        int count=0;
        if(sum%2!=0){
            return 0;
        }
        return arr.length-1;

        
    }
}