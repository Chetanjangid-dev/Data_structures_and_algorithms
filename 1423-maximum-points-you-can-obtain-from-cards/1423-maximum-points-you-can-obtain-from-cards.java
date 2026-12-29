class Solution {
    public int maxScore(int[] cardPoints, int k) {
      int n = cardPoints.length;
      int wind_size =n - k;
      int curr = 0;
       int total = 0;
      int min = Integer.MAX_VALUE;
      int start = 0;
      int end = n-1;
      for(int i = 0 ;i<wind_size;i++){
           total+=cardPoints[i];
           curr+=cardPoints[i];
      } 
      if(min > curr){
        min =curr ;
        start = 0;
        end = wind_size-1;
      }
     
      for(int i = wind_size ;i<n;i++){
         total+=cardPoints[i];
        int rem = cardPoints[i-wind_size];
        int add = cardPoints[i];
        curr+=add;
        curr-=rem;
         if(min> curr){
           min = curr ;
           start = i - wind_size+1;
            end = i;
          }
    }
    return total - min;

    }
}