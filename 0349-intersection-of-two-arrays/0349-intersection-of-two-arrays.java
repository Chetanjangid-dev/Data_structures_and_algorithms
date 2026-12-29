class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        if(nums1.length > nums2.length) return intersection(nums2,nums1);
        HashSet<Integer> set1 = new HashSet<>();
        for(int num : nums1){
            set1.add(num);
        }
        HashSet<Integer> ans =  new HashSet<>();
        for(int num : nums2){
            if(set1.contains(num) && !ans.contains(num)){
                ans.add(num);
            }
        }
        int[] res =  new int[ans.size()];
        int  i = 0;
        for(int num : ans){
          res[i] = num;
          i++;
        }
        return res;
    }
}