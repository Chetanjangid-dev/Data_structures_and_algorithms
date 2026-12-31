class Solution {
    int[][] dp ;
    int count=0;
    String s;
    int solve(int i,int j){
        if(dp[i][j]!=-0) return dp[i][j];
        if(i==j){
          count++;
          return  dp[i][j] = 1;
        }
        solve(i+1,j);
        solve(i,j-1);
        if(i+1==j){
             dp[i][j]= s.charAt(i) == s.charAt(j)?1:-1;
             if(dp[i][j]==1) count++;
             return dp[i][j];
        }
        dp[i+1][j-1] = solve(i+1,j-1);
        if(dp[i+1][j-1] ==  1 && s.charAt(i) == s.charAt(j)){
            dp[i][j] =  1;
            count++;
        }
        else
          dp[i][j]=-1;
        return dp[i][j];
    }
    public int countSubstrings(String s) {
        this.s=s;
        this.dp =  new int[s.length()+1][s.length()+1];
        // 0 - not clac 1 - true -1 false
        solve(0,s.length()-1);
        return count;

    }
}