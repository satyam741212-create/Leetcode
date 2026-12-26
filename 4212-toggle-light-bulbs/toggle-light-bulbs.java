class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer> mp=new HashMap<>();
        ArrayList<Integer> ans=new ArrayList<>(); 
        for(int i=0;i<bulbs.size();i++){
            mp.put(bulbs.get(i),mp.getOrDefault(bulbs.get(i),0)+1);
        }
        for(int x:mp.keySet()){
            if(mp.get(x)%2 !=0){
                ans.add(x);
            }
        }
        Collections.sort(ans);
        return ans;
    }
}