class Solution {
    public int lastStoneWeightII(int[] stones) {
        int n = stones.length;
        int sum =0;
        for(int i=0;i<n;i++){
            sum += stones[i];
        }
        boolean dp[] = new boolean[sum+1];
        dp[0] = true;
        if(stones[0]<=sum){
            dp[stones[0]] = true;
        }
        for(int i = 1;i<n;i++){
            boolean[] temp = new boolean[sum+1];
            temp[0] = true;
            for(int j = 1;j<=sum;j++){
                boolean take = false;
                boolean untake = dp[j];
                if(stones[i]<=j){
                    take = dp[j-stones[i]];
                }
                temp[j] = take||untake; 
            }
            dp = temp;
        }
        int mini = (int)(1e9);
        for(int i= 0;i<=sum;i++){
            if(dp[i]==true){
                mini = Math.min(mini,Math.abs((sum-i)-i));
            }
        }
        return mini;
    }
}