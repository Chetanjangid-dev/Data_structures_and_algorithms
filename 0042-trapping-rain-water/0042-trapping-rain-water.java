class Solution {
    public int trap(int[] height) {
        if(height.length<=2) return 0;
        int[] prev_max =  new int[height.length];
        int[]  next_max = new int[height.length];
        int max=0;
        for(int i = 0;i < height.length;i++){
            prev_max[i] = max;
            max = Math.max(height[i],max);
        }
        max = 0;
        for(int i = height.length-1;i>=0;i--){
            next_max[i] = max;
            max = Math.max(height[i],max);
        }
       
        int store = 0;
        for(int i = 0;i<height.length;i++){
           if( prev_max[i] <= height[i] ||  next_max[i] <= height[i] ){
            continue;
           }
           store += Math.abs(Math.min(prev_max[i],next_max[i]) - height[i]);  
        }
        return store;
    }
}