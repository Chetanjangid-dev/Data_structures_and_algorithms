class Solution {
    public int maxArea(int[] height) {
        int[] nums =height;
        int first = 0;
        int second = height.length-1;
        int max = 0;
        while(first<second){
            int cap = (second - first) * Math.min(nums[first], nums[second]);
            max  = Math.max(cap,max);
            if(nums[first]<nums[second]){
                 first++;
            }
            else{
                 second--;
            }
        }
        return max;
    }
}