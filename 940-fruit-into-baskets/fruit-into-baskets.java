class Solution {
    public int totalFruit(int[] arr) {
    int l=0,r=0,ml=0;
    HashMap<Integer,Integer> map=new HashMap<>();
    while(r<arr.length){
         int freq = map.getOrDefault(arr[r], 0);
        map.put(arr[r],freq+1);
        if(map.size()>2){
            while(map.size()>2){
             map.put(arr[l], map.get(arr[l]) - 1);
             if(map.get(arr[l])==0){
                map.remove(arr[l]);
             }
             l++;    
            }  
        }
        if(map.size()<=2){
            ml=Math.max(ml,r-l+1);
        }
        r++;
    }
    return ml;
    }
}