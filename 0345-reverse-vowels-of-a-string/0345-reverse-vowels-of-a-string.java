

class Solution {
    public String reverseVowels(String s) {
       char[] chars = new char[s.length()];
       for(int i= 0;i<s.length();i++){
           chars[i] = s.charAt(i);
       }
       StringBuilder sb =  new StringBuilder();
       int first = 0;
       int second = s.length()-1;
       while (first<second) {
        char ch1 = Character.toLowerCase(chars[first]) ;
        char ch2 =  Character.toLowerCase(chars[second]) ;
        if(ch1 != 'a' &&  ch1 != 'e' && ch1 != 'i' && ch1 != 'o' && ch1 != 'u' ){
            first++;
            continue;
        }
        if(ch2 != 'a' &&  ch2 != 'e' && ch2 != 'i' && ch2 != 'o' && ch2 != 'u' ){
           second--;
           continue;
        }
        char temp =  chars[first];
        chars[first]=chars[second];
        chars[second] = temp;
        first++;
        second--;
       }
       for(char ch:chars){
        sb.append(ch+"");
       }
       return  sb.toString();

    }
}