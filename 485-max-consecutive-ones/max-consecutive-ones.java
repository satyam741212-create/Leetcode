class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int i=0;
        int j=0;
        int max=0;
        while(j<nums.length){
         if(nums[j]==1){
            j++;
         }
         else{ 
            max=Math.max(max,j-i);
         j++;
        i=j;
         }
        }
            max = Math.max(max, j - i);
        return max;
    }
}