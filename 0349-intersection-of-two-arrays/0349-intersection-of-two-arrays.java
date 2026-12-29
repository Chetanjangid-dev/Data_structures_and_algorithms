class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> set1 = new HashSet<>();
        HashSet<Integer> set2 = new HashSet<>();
        for(int num : nums1){
            set1.add(num);
        }
        for(int num : nums2){
            set2.add(num);
        }
        List<Integer> ans =  new ArrayList<>();
        for(int num : set1){
            if(set2.contains(num)){
                 ans.add(num);
            }
        }
        int[] res =  new int[ans.size()];
        for(int i = 0; i<ans.size();i++){
            res[i] = ans.get(i);
        }
        return res;
        
    }
}