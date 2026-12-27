class Solution {
    public int change(int amount, int[] coins) {
        int dp[][] = new int[coins.length][amount+1];
        for(int i = 0;i<=amount;i++){
            if(i%coins[0] == 0){
                dp[0][i] = 1;
            }
            else{
                dp[0][i] = 0;
            }
        }
        for(int i = 1;i<coins.length;i++){
            for(int j = 0;j<=amount;j++){
                int untake = dp[i-1][j];
                int take = 0;
                if(coins[i]<=j){
                    take = dp[i][j-coins[i]];
                }
                dp[i][j] =  take+untake;
            }
        }
        return dp[coins.length-1][amount];
    }
    // static int f(int idx,int amount,int[] a,int[][] dp){
    //     if(idx==0){
    //         if(amount%a[0]==0)return 1;
    //         else return 0;
    //     }
    //     if(dp[idx][amount]!=-1)return dp[idx][amount];
    //     int untake = f(idx-1,amount,a,dp);
    //     int take = 0;
    //     if(a[idx]<=amount){
    //         take = f(idx,amount-a[idx],a,dp);
    //     }
    //     return dp[idx][amount] =  take+untake;
    // }
}