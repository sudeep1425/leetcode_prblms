class Solution {
    public int coinChange(int[] coins, int amount) {
        if(amount == 0)return 0;
        int[][] dp = new int[coins.length][amount+1];
        for(int i = 0;i<=amount;i++){
            if(i%coins[0]==0){
                dp[0][i] = i/coins[0];
            }else{
                dp[0][i] = (int)1e9;
            }
        }
        for(int i = 1;i<coins.length;i++){
            for(int j = 0;j<=amount;j++){
                int nottake = dp[i-1][j];
                int take = (int)1e9;
                if(coins[i]<=j){
                    take = 1 + dp[i][j-coins[i]];
                }
                dp[i][j] = Math.min(take,nottake);
            }
        }
        // int ans = f(coins,amount,coins.length-1,dp);
        return dp[coins.length-1][amount] >= (int)1e9?-1:dp[coins.length-1][amount];
    }
    
}