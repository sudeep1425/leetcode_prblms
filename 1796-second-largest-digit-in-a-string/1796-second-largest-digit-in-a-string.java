class Solution {
    public int secondHighest(String s) {
        int min1 = Integer.MIN_VALUE,min2 = Integer.MIN_VALUE;
        for(int i =0;i<s.length();i++){
            if(s.charAt(i)>='0'&&s.charAt(i)<='9'){
                int ch = s.charAt(i)-'0';
                if(ch>min1){
                    min2 = min1;
                    min1 = ch;
                }else if(ch>min2&&min1!=ch){
                    min2 = ch;
                }
            }
        }
        // return min2;
        if(min2!=Integer.MIN_VALUE){
            return min2;
        }else{
            return -1;
        }
    }
}