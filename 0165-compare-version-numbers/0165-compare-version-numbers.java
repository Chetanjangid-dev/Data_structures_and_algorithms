class Solution {
    String version1,version2;
    int  compare(int p1, int p2){
        if(p1 >= version1.length() && p2 >= version2.length() ){
            return 0;
        }
        int i = p1;
        int j=p2;
        while(i<version1.length() && version1.charAt(i) != '.'){
            i++;
        }
        while(j<version2.length() && version2.charAt(j) != '.'){
            j++;
        }
        int n1 =0;
        if(p1 < version1.length() )
          n1 =  Integer.parseInt(version1.substring(p1,i)); 
        int n2 =0;
        if(p2<version2.length())
          n2 = Integer.parseInt(version2.substring(p2,j));
        if(n1>n2){
            return 1 ;
        }
        if(n2>n1){
            return -1;
        }
        return compare(i+1,j+1);

    }
    public int compareVersion(String version1, String version2) {
       this.version1=version1;
       this.version2=version2;
       return compare(0,0);
    }
} 