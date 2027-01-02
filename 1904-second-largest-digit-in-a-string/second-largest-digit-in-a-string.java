class Solution {
    public int secondHighest(String s) {
        int[] arr=new int[s.length()];
        int j=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
               arr[j++]=ch-'0';
            }
        }
        int max1=arr[0];
        int max2=-1;
        for(int i=0;i<j;i++){
            if(arr[i]>max1){
                max2=max1;
                max1=arr[i];
            }
            if(arr[i]>max2 && arr[i]<max1){
                max2=arr[i];
            }
        }
        return max2;
    }
}