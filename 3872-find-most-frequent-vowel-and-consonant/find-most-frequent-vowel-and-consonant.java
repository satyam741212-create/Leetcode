class Solution {
    public int maxFreqSum(String s) {
    HashMap<Character,Integer> map=new HashMap<>();
    int maxVowel=0,maxCons=0;
    for(int i=0;i<s.length();i++){
        char ch=s.charAt(i);
        map.put(ch,map.getOrDefault(ch,0)+1);
        if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'){
            maxVowel=Math.max(maxVowel,map.get(ch));
        }
        else{
            maxCons=Math.max(maxCons,map.get(ch));
        }
    }
    return maxVowel+maxCons;  
    }
}