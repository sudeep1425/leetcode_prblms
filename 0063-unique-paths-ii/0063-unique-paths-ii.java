class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length,n = obstacleGrid[0].length;
        int[] dp = new int[n+1];
        for(int i=0;i<m;i++){
            int[] temp = new int[n+1];
            for(int j=0;j<n;j++){
                if(j>=0&&i>=0&&obstacleGrid[i][j]==1){
                    temp[j] = 0;
                    continue;
                }else if(j==0&&i==0){
                    temp[0]=1;
                    continue;
                }else{
                    int up =0;
                    int left =0;
                    if(i>0){
                        up = dp[j];
                    }
                    if(j>0){
                        left = temp[j-1];
                    }
                    temp[j] = up+left;
                }
            }
            dp = temp;
        }
        return dp[n-1];
    }
}