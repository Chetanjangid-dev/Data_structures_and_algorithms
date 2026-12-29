class Solution {
    public boolean isPalindrome(String s) {
        int first = 0 ;
        int second  = s.length()-1;
        while(first<second){
            char c1 = Character.toLowerCase(s.charAt(first));
            char c2 =  Character.toLowerCase(s.charAt(second));
            if(!Character.isLetterOrDigit(c1)){
                first++;
                continue;
            }
            if(!Character.isLetterOrDigit(c2)){
                second--;
                continue;
            }
            if(c1!=c2) return false;
            first++;
            second--;            
        }
        return true;
    }
}