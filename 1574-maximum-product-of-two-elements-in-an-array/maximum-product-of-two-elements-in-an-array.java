class Solution {
    public int maxProduct(int[] nums) {
//    for(int i=0;i<nums.length;i++){
//     for(int j=i+1;j<nums.length;j++){
//         ans = Math.max(ans, (nums[i] - 1) * (nums[j] - 1));
//     }
//    }
//    Arrays.sort(nums);
//    ans=(nums[nums.length-1]-1)*(nums[nums.length-2]-1);
//    return ans;
  int max1=Integer.MIN_VALUE;
  int max2=Integer.MIN_VALUE;
  for(int i=0;i<nums.length;i++){
    if(nums[i]>max1){
        max2=max1;
        max1=nums[i];
    }
    else if(nums[i]==max1 || nums[i]>max2 && nums[i]<max1){
        max2=nums[i];
    }
  }
  int ans=(max1-1)*(max2-1);
  return ans;
    }
}