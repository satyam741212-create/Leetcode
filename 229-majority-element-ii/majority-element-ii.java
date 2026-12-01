class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n=nums.length;
    ArrayList<Integer> ans=new ArrayList<>();
    HashMap<Integer,Integer> map=new HashMap<>();
    for(int ele:nums){
        if(map.containsKey(ele)){
            map.put(ele,map.get(ele)+1);
        }
        else{
            map.put(ele,1);
        }
    }
    for(int ele:map.keySet()){
        if(map.get(ele)>n/3){
            ans.add(ele);
        }
    } 
    return ans;
    }
}