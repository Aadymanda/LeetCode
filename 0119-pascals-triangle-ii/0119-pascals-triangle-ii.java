class Solution {
    public int comb(int n,int d){
        if(d==0)return 1;
        long ans=1;
       
        for(int i=1;i<=d;i++){
           ans=ans*n/i;
           n--;
        }
        return (int)ans;
    }
    public List<Integer> getRow(int r) {
        List<Integer> a=new ArrayList<>();
        for(int i=0;i<=r;i++){
            a.add(comb(r,i));

        }
        return a;
        
    }
}