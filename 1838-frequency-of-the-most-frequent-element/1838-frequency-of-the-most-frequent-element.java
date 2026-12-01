class Solution {
    public int maxFrequency(int[] arr, int k) {
        long sum=0;
        int l=0;
        int r=0;
        int max=1;
        Arrays.sort(arr);
        while(r<arr.length){
            int len=r-l+1;
            if(sum+arr[r]+k>=(long)arr[r]*len){
                sum+=arr[r];
                max=Math.max(max,len);
                r++;
            }
            else{
                sum-=arr[l];
                l++;
            }
           

        }
        return max;
        
    }
}