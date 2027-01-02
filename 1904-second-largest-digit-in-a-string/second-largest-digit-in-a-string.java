class Solution {
    public int secondHighest(String s) {
        char[] c = s.toCharArray();
        int first = -1;
        int second = -1;
        for(int i=0;i<c.length;i++){
            if(Character.isDigit(c[i])){
                int digit = c[i]-'0';
                if(digit > first){
                    second = first;
                    first = digit;
                }else if(digit > second && digit < first){
                    second = digit;
                }
            }
        }
        return second;
    }
}