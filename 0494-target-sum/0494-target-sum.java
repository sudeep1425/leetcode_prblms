class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        return x(nums,target);
    }

    static int x(int[] nums,int target){
        int s = 0;
        for(int n:nums){
            s += n;
        }
        int k = s-target;
        if(k<0||k%2!=0)return 0;
        return f(nums,k/2);
    }

    static int f(int[] a,int k){
        int dp[][] = new int[a.length][k+1];
        dp[0][0] = 1;

        if(a[0] == 0){
            dp[0][0] = 2;
        }
        else if(a[0] <= k){
            dp[0][a[0]] = 1;
        }
        for(int i =1 ;i<a.length;i++){
            for(int j = 0;j<= k;j++){
                int not = dp[i-1][j];
                int take = 0;
                if(a[i]<=j){
                    take = dp[i-1][j-a[i]];
                }
                dp[i][j] = (take+not);
            }
        }
        return dp[a.length-1][k];
    }
}