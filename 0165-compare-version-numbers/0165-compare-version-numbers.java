class Solution {
    public int compareVersion(String version1, String version2) {
       int i = 0;
       int j = 0;
       while(i<version1.length() || j < version2.length()){
          int p1 = i;
          int p2 = j;
          while(i<version1.length() && version1.charAt(i)!='.'){
            i++;
          }     
          while(j<version2.length() && version2.charAt(j)!='.'){
            j++;
          }  
          int n1 = 0, n2=0;
          if(p1<version1.length()){
            n1 = Integer.parseInt(version1.substring(p1,i));
          }
          if(p2<version2.length()){
            n2 = Integer.parseInt(version2.substring(p2,j));
          }
          if(n1 > n2) return 1;
          if(n2>n1) return -1;
          i++;
          j++;
       }
       return 0;
    }
} 