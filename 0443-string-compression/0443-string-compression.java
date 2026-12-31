class Solution {
    public int compress(char[] chars) {
       int f = 0,s=0,w=0;
       while(s<chars.length){
        while(s<chars.length && chars[f] == chars[s] ){
            s++;
        }
        int count = s -f;
        chars[w] = chars[f];
        w++;
        //digit etxratcionc code
        if(count != 1){
          int div = 1;
          while(count/div>=10){
             div*=10;
          }
          while(div>0){
            int digit = count/div;
            chars[w] =(char)('0'+ digit) ;
            w++;
            count = count%div;
            div/=10;
          }
        }
        f=s;
       }
       return w; 
    }
}