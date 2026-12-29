class Solution {
    public int minInsertions(String s) {
        int cnt = s(s);
        return s.length()-cnt;
    }

    public int s(String s) {
        int dp[][] = new int[s.length()][s.length()];
        for(int i =0;i<s.length();i++){
            Arrays.fill(dp[i],-1);
        }
        return f(s,s.length()-1,0,dp);
    }
    

    static int f(String s,int i1,int i2,int[][] dp){
        if(i1<0||i2>s.length()-1){
            return 0;
        }
        if(dp[i1][i2]!=-1)return dp[i1][i2];
        if(s.charAt(i1)==s.charAt(i2)){
            return dp[i1][i2] = 1+f(s,i1-1,i2+1,dp);
        }else{
            return dp[i1][i2] = Math.max(f(s,i1-1,i2,dp),f(s,i1,i2+1,dp));
        }
    }
    
}