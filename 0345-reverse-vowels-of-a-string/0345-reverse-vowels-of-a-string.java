

class Solution {
    public String reverseVowels(String s) {
       StringBuilder sb =  new StringBuilder(s);
       int first = 0;
       int second = s.length()-1;
       while (first<second) {
        char ch1 = Character.toLowerCase(s.charAt(first)) ;
        char ch2 =  Character.toLowerCase(s.charAt(second)) ;
        if(ch1 != 'a' &&  ch1 != 'e' && ch1 != 'i' && ch1 != 'o' && ch1 != 'u' ){
            first++;
            continue;
        }
        if(ch2 != 'a' &&  ch2 != 'e' && ch2 != 'i' && ch2 != 'o' && ch2 != 'u' ){
           second--;
           continue;
        }

        sb.setCharAt(first, s.charAt(second));
         sb.setCharAt(second, s.charAt(first));
        first++;
        second--;
       }
       return  sb.toString();

    }
}