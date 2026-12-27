class Solution {
    public double average(int[] salary) {
     int min=Integer.MAX_VALUE;
     int max=Integer.MIN_VALUE;
     for(int i=0;i<salary.length;i++){
        if(salary[i]>max){
            max=salary[i];
        }
        if(salary[i]<min){
            min=salary[i];
        }
     }
     long sum=0;
     for(int i=0;i<salary.length;i++){
        sum +=salary[i];
     }
     sum= sum-(max+min);
      double avg=(double)sum/(salary.length-2);
     return avg;
    }
}