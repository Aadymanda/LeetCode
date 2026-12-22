class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer>hm=new HashMap<>();
        for(int i=0;i<s.length();i++){
            hm.put(s.charAt(i),hm.getOrDefault(s.charAt(i),0)+1);
        }
        List<Integer> l=new ArrayList<>(hm.values());
        Collections.sort(l);
        int ans=0;
        int i=0;
        while(l.size()>k){
           ans+=l.get(i);
           l.remove(i);
        }
        return ans;

    }
}