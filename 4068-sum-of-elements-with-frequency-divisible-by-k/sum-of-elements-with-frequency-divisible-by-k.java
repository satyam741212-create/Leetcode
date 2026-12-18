class Solution {
    public int sumDivisibleByK(int[] nums, int k) {
     
        int[] arr=new int[101];
        for(int i=0;i<nums.length;i++){
            arr[nums[i]]++;
        }
        int sum=0;
      for(int i=0;i<nums.length;i++){
        if(arr[nums[i]]%k==0){
            sum +=nums[i]*arr[nums[i]];
            arr[nums[i]] = 0;
        }
      }
        return sum;
    }
} 
  // HashMap<Ineteger,Integer> map=new HashMap<>();
        // for(int x:nums){
        //     map.put(x,map.getOrDefault(x,0)+1);
        // }
        // int sum=0;
        // for(int x:nums){
        //     if(map.get(x)%k==0){
        //         map.getKey()
        //     }
        // }