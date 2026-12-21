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
    

    static boolean f(int[] a,int k){
        int n = a.length;
        boolean dp[] = new boolean[k+1];
        dp[0] = true;
        if(a[0]<=k){
            dp[a[0]] = true;
        }
        for(int i=1;i<n;i++){
            boolean temp[] = new boolean[k+1];
            temp[0] = true;
            for(int j= 1;j<=k;j++){
                boolean take = false;
                boolean untake = dp[j];
                if(a[i]<=j){
                    take = dp[j-a[i]];
                }
                temp[j] = take||untake;
            }
            dp = temp;
        }
        return dp[k];
    }
}