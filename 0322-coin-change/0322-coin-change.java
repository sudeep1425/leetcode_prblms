class Solution {
    public int coinChange(int[] coins, int amount) {
        if(amount == 0)return 0;
        int[][] dp = new int[coins.length][amount+1];
        for(int i = 0;i<coins.length;i++){
            Arrays.fill(dp[i],-1);
        }
        int ans = f(coins,amount,coins.length-1,dp);
        return ans >= (int)1e9?-1:ans;
    }
    static int f(int[] a,int k,int idx,int[][] dp){
        if(idx == 0){
            if((k%a[idx])==0)return k/a[idx];
            else return (int)1e9;
        }
        if(dp[idx][k]!=-1)return dp[idx][k];
        int nottake = f(a,k,idx-1,dp);
        int take = (int)1e9;
        if(a[idx]<=k){
            take = 1 + f(a,k-a[idx],idx,dp);
        }
        return dp[idx][k] = Math.min(take,nottake);
    }
}