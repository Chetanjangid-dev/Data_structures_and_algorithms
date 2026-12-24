class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ans =  new ArrayList<>();
        if(nums.length<3) return  ans;
        Arrays.sort(nums);
        int target = 0;
        int p1 =1;
        int p2 = nums.length-1;
        for(int i = 0 ;i<nums.length-2;i++){
           //outer duplicates
           if(i>0 && nums[i-1] == nums[i]){
             continue;
           }
           p1 = i+1;
           p2 = nums.length-1;
           while(p1<p2){
             //inner duplicates
             if(p1>i+1 && nums[p1] == nums[p1-1]){
                p1++;
                continue;
             }
             if( p2<nums.length-1 && nums[p2] == nums[p2+1]){
                p2--;
                continue;
             }
             int curr_sum = nums[p1] + nums[p2];
             if(target - nums[i] == curr_sum){
                List<Integer> triplet =  new ArrayList<>();
                triplet.add(nums[p1]);
                 triplet.add(nums[p2]);
                   triplet.add(nums[i]);
                    ans.add(triplet);
                   p1++;
                   p2--;
             }
             else if( target - nums[i] > curr_sum  ){
                p1++;
             }
             else{
                p2--;
             }
           }
        }
        return ans;

    }
}