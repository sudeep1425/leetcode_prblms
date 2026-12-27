class Solution {
    public int change(int amount, int[] coins) {
        int dp[] = new int[amount+1];
        for(int i = 0;i<=amount;i++){
            if(i%coins[0] == 0){
                dp[i] = 1;
            }
            else{
                dp[i] = 0;
            }
        }
        for(int i = 1;i<coins.length;i++){
            int[] temp = new int[amount+1];
            for(int j = 0;j<=amount;j++){
                int untake = dp[j];
                int take = 0;
                if(coins[i]<=j){
                    take = temp[j-coins[i]];
                }
                temp[j] =  take+untake;
            }
            dp = temp;
        }
        return dp[amount];
    }
    
}