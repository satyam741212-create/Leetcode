class Solution {
    public int lengthOfLongestSubstring(String s) {
     HashSet<Character> set=new HashSet<>();
      int maxSum=0;
      int sum=0;
      int l=0; int r=0;
      while(r<s.length()){
        char ch=s.charAt(r);
        // if(set.contains(ch)){
        //     set.clear();
        //     l=l+1;
        //     r=l;
        // }
          while (set.contains(ch)) {
                set.remove(s.charAt(l));
                l++;
            }
        
        // set.add(ch);
        // sum=sum+1;
        // maxSum=Math.max(maxSum,sum);
        // r++;
        set.add(ch);

            maxSum = Math.max(maxSum, r - l + 1);

            r++;
      }
      return maxSum;
    }
}