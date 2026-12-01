class Solution {
    public int mostFrequentEven(int[] nums) {
      HashMap<Integer,Integer> map=new HashMap<>();
     for(int x:nums){
        if(map.containsKey(x)){
            int freq=map.get(x);
            map.put(x,freq+1);
        }
        else{
            map.put(x,1);
        }
     }
     int maxfreq=0;
     int ans=-1;
     for(int x: map.keySet()){
        if(x%2==0){
            int freq=map.get(x);
            if(freq>maxfreq || (freq==maxfreq && x<ans)){
                maxfreq=freq;
                ans=x;
            }
        }
     }
     return ans;
    }
}