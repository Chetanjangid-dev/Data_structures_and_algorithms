class Solution {
    boolean palindrome(int i,int j,String s){
        while(i<j){
          if(s.charAt(i)!=s.charAt(j)){
             return false;
          }
          i++;
          j--;
        }
        return true;
    }
    public int countSubstrings(String s) {
     int count = s.length();
     for(int i = 0 ;i < s.length()-1;i++){
       for(int  j = i+1;j<s.length();j++){    
        if(palindrome(i,j, s)){
            count++;    
        }
       }
    }
    return count;
    }
}