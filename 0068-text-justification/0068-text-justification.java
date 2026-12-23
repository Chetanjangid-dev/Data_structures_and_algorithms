class Solution {
    String[] words;
    int maxWidth;
    String makespace(int count){
       StringBuilder sb =  new StringBuilder();
       for(int i = 0;i<count;i++){
        sb.append(" ");
       }
       return sb.toString();
    }
    String Build_normal_line(int start , int end , int spaces){
       StringBuilder line =  new StringBuilder();
       if(start ==  end){
          line.append(words[start] + makespace(spaces));
       }
       else{
          int gaps =  end - start;
          int default_space =  spaces/gaps;
          int remainder_space = spaces%gaps;
          for(int i =  start ;i<=end;i++){
            if(i<end){
                int total_space ;
                if(remainder_space>0){
                    total_space =  default_space + 1;
                    remainder_space--;
                }
                else{
                    total_space =  default_space;
                }
                line.append(words[i]+makespace(total_space));                
            } 
            else{
                line.append(words[i]);
            }
          }
       }
       return line.toString();
    }
    String Build_last_line(int start,int end){
       StringBuilder line =  new StringBuilder();
       for(int i = start; i<=end;i++){
         if(i<end){
            line.append(words[i]+" ");
         }
         else{
            line.append(words[i]);
         }
       }
       line.append(makespace(maxWidth - line.length()));
       return line.toString();
    }
    public List<String> fullJustify(String[] words, int maxWidth) {
      this.words = words;
      this.maxWidth = maxWidth;
      int i = 0 ;
      List<String>  Lines =  new ArrayList<>();
      while(i<words.length){
        int spaces = 0;
        int capacity = maxWidth;
        int start  = i;
        int end = start;
        while(capacity>0){
            if(i < words.length && capacity == maxWidth &&  capacity-words[i].length() >=0 ){
                capacity = capacity-words[i].length();
                end = i;
                i++;
            }
            else if(i < words.length && capacity <maxWidth && capacity-words[i].length()-1 >=0 ){
                 spaces++;
                 capacity = capacity-words[i].length()-1;
                 end = i;
                 i++;
            }
            else{
                spaces += capacity;
                capacity = 0;
            }
        }
        String line;
        if(end+1 == words.length){
            line =  Build_last_line(start,end);
        }
        else{
          line =  Build_normal_line(start,end,spaces);
        }
        Lines.add(line);
      }
      return Lines;
    }
}