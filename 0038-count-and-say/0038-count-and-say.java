class Solution {

    String encode(String rle){
        StringBuilder sb =  new StringBuilder();
        int first  = 0;
        int second = 0;
        while(second<rle.length() || first<rle.length()){
            while(second<rle.length() && rle.charAt(first) == rle.charAt(second)){
                second++;
            }
            int count =  second - first;
            sb.append(count+""+rle.charAt(first));
            first = second;
        }
        return sb.toString();
    }
    public String countAndSay(int n) {
        String rle = "1";
        for(int i=2;i<=n;i++){
            rle  = encode(rle);
        }
        return rle;
    }
}