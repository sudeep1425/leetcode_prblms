class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;
        int[] dp = new int[m+1];
        // dp[0][0] = matrix[0][0];
        for(int i=0;i<m;i++){
            dp[i] = matrix[0][i];
        }
        for(int i=1;i<n;i++){
            int temp[] = new int[m+1];
            for(int j=0;j<m;j++){
                // int up = 0;
                int left =Integer.MAX_VALUE;
                int right =Integer.MAX_VALUE;
                // if(i==0&&j==0){
                //     temp[0] = matrix[0][0];
                //     continue;
                // }
                int up = matrix[i][j]+dp[j];
                if(j>0)left = matrix[i][j]+dp[j-1];
                if(j<m-1) right = matrix[i][j]+ dp[j+1];
                temp[j] = Math.min(up,Math.min(right,left));
            }
            dp = temp;
        }
        int ans = Integer.MAX_VALUE;
        for(int i=0;i<m;i++){
            ans = Math.min(ans,dp[i]);
        }
        return ans;
    }
}