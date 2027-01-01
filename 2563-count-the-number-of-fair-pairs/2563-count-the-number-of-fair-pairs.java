class Solution {
    int minRange(int n , int i ,int j,int[] arr){
      if(arr[j]<n) return -1;
      int low = i;
      int high = j;
      while(low<high){
        int mid = (low+high)/2;
        if(arr[mid]>=n){
            high = mid;
        }
        else{
            low=mid+1;
        }
      }
      return low;
    }
    int maxRange(int n , int i ,int j,int[] arr){
      if(arr[i]>n) return -1;
      int low = i;
      int high = j;
      while(low<high){
        int mid = (low+high+1)/2;
        if(arr[mid]<=n){
            low = mid;
        }
        else{
             high=mid-1;
        }
      }
      return low;
    }
    public long countFairPairs(int[] nums, int lower, int upper) {
       Arrays.sort(nums);
      // System.out.println(Arrays.toString(nums));
      long count=0;
       for(int i =0;i<nums.length-1;i++){
          int min_index =  minRange( lower- nums[i],i+1,nums.length-1,nums);
          int max_index =  maxRange(upper- nums[i],i+1,nums.length-1,nums);
        //   System.out.println("for "+i+" min  = "+min_index+" max ="+max_index);
          if(min_index == -1 || max_index == -1) continue;
          count += (long)max_index-min_index+1;        
       }        
       return count;
    }
}