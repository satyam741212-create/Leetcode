class Solution {
    public int countPartitions(int[] nums) {
        int total=0;
        for(int x:nums){
           total +=x;
        }
        int count=0;
        int prefix=nums[0];
        for(int i=1;i<nums.length;i++){
            prefix +=nums[i];
            int suffix=total-prefix;
            if((prefix-suffix)%2==0) count++;
        }
        return count;
    }
}