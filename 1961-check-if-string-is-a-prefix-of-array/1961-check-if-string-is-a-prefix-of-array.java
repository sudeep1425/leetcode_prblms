class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i=0;
        for(String g : words){
            for(char ch:g.toCharArray()){
                if(i>=s.length()||ch!=s.charAt(i)){
                    return false;
                }
                i++;
            }
            if(i==s.length()){
                return true;
            }
        }
        return false;
    }
}