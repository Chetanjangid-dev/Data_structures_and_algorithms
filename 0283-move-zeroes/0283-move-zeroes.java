class Solution {
    public void moveZeroes(int[] nums) {
        int write= 0;
        int read=0;
        while(read<nums.length){
            if(nums[write] != 0){
                write++;
                read++;
            }
            else if(nums[read] != 0 ){
                int temp = nums[read] ;
                nums[read] = nums[write];
                nums[write] = temp;
                read++;
                write++;
            }
            else{
                read++;
            }
        }
    }
}