class Solution {
    String  s;
    int count= 0;
    int[][] dp;
    int  count_palindrome(int i , int j){
         if(dp[i][j] != 0 ) return dp[i][j];
         if(i == j ) 
         {  count++;
            return dp[i][j] =  1;
         }
         count_palindrome(i+1,j);
         count_palindrome(i,j-1);
         int res = s.charAt(i) == s.charAt(j) && ( i+1 ==j || count_palindrome(i+1,j-1) == 1 )?1:-1;
         if(res == 1) count++;
         return dp[i][j] = res; 
    }
    public int countSubstrings(String s) {
        //0  will inidtce res is not stored
        // 1  will indocate res is true;
        // -1 will indicte res is false
        this.s=s;
         this.dp = new int[s.length()][s.length()];
        count_palindrome(0,s.length()-1);
        return count;                        
    }
}