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
         if(i+1 == j){
            if(s.charAt(i) == s.charAt(j)){
                dp[i][j] =1;
                count++;
            }
            else{
                dp[i][j]=-1;
            }
            count_palindrome(i,i);
            count_palindrome(j,j);
            return dp[i][j];
         }
          ///it will ony chec thath ki curr i j branch exoplored h ya nhi agr h to is branche k sare vallid pladirmomes cout k rliye gye h to jsu return trhe fntion with whateev the res of brbach is 
         int res;      
         if(dp[i+1][j-1]!=0) res =  dp[i+1][j-1];
         else{ res = count_palindrome(i+1,j-1);}
         if(res == 1  && s.charAt(i) == s.charAt(j)){
           dp[i][j]=1;
            count++;
         }
         else{
            dp[i][j]=-1;
         }
         dp[i+1][j] = count_palindrome(i+1,j);
         dp[i][j-1] = count_palindrome(i,j-1);
         return dp[i][j];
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