class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int first = m-1;
        int second = n-1;
        int p = m+n-1;
          System.out.println(Arrays.toString(nums1));
            System.out.println(Arrays.toString(nums2));
        while(first>=0 && second>=0 ){
            if( nums1[first] > nums2[second] ){
               nums1[p] = nums1[first];
               first--;
            }
            else{
                nums1[p] = nums2[second];
                second--;
            }
            p--;
        }
        for(int i = 0 ;i <= second ; i++){
            nums1[i] = nums2[i];
        }
    }
}