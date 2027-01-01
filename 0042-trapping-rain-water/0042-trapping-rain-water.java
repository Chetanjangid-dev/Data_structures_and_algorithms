class Solution {
    public int trap(int[] height) {
       int left = 0;
       int right= height.length-1;
       int lms=0;
       int rms=0;
       int res =0;
       while(left<right){
          lms = Math.max(lms,height[left]);
          rms=Math.max(rms,height[right]);
          int contri;
          if(height[left]<height[right]){
             lms=Math.max(lms,height[left]);
              contri = Math.min(rms,lms) -height[left];
             left++;
          }
          else{
             rms=Math.max(rms,height[right]);
               contri = Math.min(rms,lms) -height[right];
              right--;
          }
          
          res+=contri;
       }
       return res;
    }
}