class Solution {
    public int cherryPickup(int[][] grid) {
        int n = grid.length,m = grid[0].length;
        int dp[][] = new int[m+1][m+1];
        for(int i=0;i<m;i++){
            for(int j = 0;j<m;j++){
                if(i==j){
                    dp[i][j] = grid[n-1][i];
                }else{
                    dp[i][j] = grid[n-1][i]+grid[n-1][j];
                }
            }
        }

        for(int i=n-2;i>=0;i--){
            int temp[][] = new int[m+1][m+1];
            for(int j1 =0;j1<m;j1++){
                for(int j2 = 0;j2<m;j2++){
                    int maxi =Integer.MIN_VALUE;
                    for(int dj1 = -1;dj1<=1;dj1++){
                        for(int dj2 = -1;dj2<=1;dj2++){
                            int nj1 = j1+dj1,nj2 = j2+dj2;
                            int value =0;
                            if((nj1>=0)&&(nj1<m)&&(nj2>=0)&&(nj2<m)){
                                if(j1==j2){
                                    value = grid[i][j1];
                                }else{
                                    value = grid[i][j1]+grid[i][j2];
                                }
                                value += dp[nj1][nj2];
                                maxi = Math.max(maxi,value);
                            }
                        }
                    }
                    temp[j1][j2] = maxi;
                }
            }
            dp = temp;
        }
        return dp[0][m-1];
    }
}