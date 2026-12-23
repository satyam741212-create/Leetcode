class Solution {
    public int[] runningSum(int[] nums) {
       int prefix=nums[0];
       for(int i=1;i<nums.length;i++){
        prefix +=nums[i];
        nums[i]=prefix;
       }
       return nums; 
    }
}