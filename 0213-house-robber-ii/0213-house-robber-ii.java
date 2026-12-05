class Solution {
    
    public int rob(int[] arr) {
        int n=arr.length;
        if(n==1){
            return arr[0];
        }
        if(n==2){
            return Math.max(arr[0],arr[1]);
        }
        if(n==3){
            int a=Math.max(arr[0],arr[1]);
            int b=Math.max(a,arr[2]);
            return b;
        }
        int brr[]=new int[n-1];
        int crr[]=new int[n-1];
        for(int i=0;i<n-1;i++){
           brr[i]=arr[i];
           crr[i]=arr[i+1];
        }
        int dpb[]=new int[n-1];
        int dpc[]=new int[n-1];
        Arrays.fill(dpb,-1);
        Arrays.fill(dpc,-1);

        return Math.max(max(brr,n-2,dpb),max(crr,n-2,dpc));
        
    }
    public int max(int arr[],int i,int dp[]){
        
        if(i==0)return arr[0];
        if(i<0)return 0;
        if(dp[i]!=-1)return dp[i];
        int pick=arr[i]+max(arr,i-2,dp);
        int not=max(arr,i-1,dp);
        return dp[i]= Math.max(pick,not);
        

    }
}