class Solution {
    public int removeDuplicates(int[] nums) {
     HashMap<Integer,Integer> map=new HashMap<>();
     int k=0;
     for(int x:nums){
        int freq=map.getOrDefault(x,0);
        if(freq<2){
            map.put(x,freq+1);
            nums[k]=x;
            k++;
        }
     }
     return k;
    }
}