class Solution {
    public int sumOfGoodIntegers(int n, int k) {
        int i=(n-k)<0?0:n-k;
        int sum=0;
        while(i<=n+k){
            if((n&i)==0){
                sum+=i;
            }
            i++;
        }
        return sum;
        
    }
}