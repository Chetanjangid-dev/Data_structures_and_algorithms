class Solution {
    public int removeDuplicates(int[] nums) {
     int read = 0;
     int write =0;
     while(read < nums.length){
        if(nums[read] != nums[write]) {
           int t = nums[write+1];
           nums[write+1] = nums[read];
           nums[read] =t;
           write++;
          }
        read++;
     }   
     return write+1;
    }
}