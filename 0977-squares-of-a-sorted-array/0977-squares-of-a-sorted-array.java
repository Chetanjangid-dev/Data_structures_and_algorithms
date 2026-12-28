class Solution {
    public int[] sortedSquares(int[] nums) {
       if(nums.length == 0) return nums;
       int[] ans =  new int[nums.length];
       int p1 = 0;
       int p2 = nums.length-1;
       int prev = ans.length-1;
       while(p1<=p2){
        if( Math.abs(nums[p1]) > Math.abs(nums[p2]) ){
            ans[prev] = nums[p1] * nums[p1];
            p1++;
        }
        else{
            ans[prev] = nums[p2] * nums[p2];
            p2--;
        } 
        prev--;
       } 
       return ans;
    }
}