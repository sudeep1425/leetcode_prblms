class Solution {
    public boolean canPartition(int[] nums) {
        int sum = 0;
        for(int a:nums){
            sum += a;
        }
        int target = sum/2;
        if(sum%2!=0)return false;
        return f(nums,target);
    }
    

    static boolean f(int[] arr,int target){
        int n = arr.length;
        boolean[][] dp = new boolean[n+1][target+1];
        for(int i=0;i<n;i++){
            dp[i][0] = true;
        }
        if(arr[0]<=target){
            dp[0][arr[0]]=true;
        }
        for(int i = 1;i<n;i++){
            for(int j = 1;j<=target;j++){
                boolean untake = dp[i-1][j];
                boolean take = false;
                if(arr[i]<=j){
                    take = dp[i-1][j-arr[i]];
                }
                dp[i][j] = take||untake;
            }
        }
        return dp[n-1][target];
    }
}