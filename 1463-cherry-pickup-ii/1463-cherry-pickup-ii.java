class Solution {
    public int cherryPickup(int[][] grid) {
        int n = grid.length,m = grid[0].length;
        int dp[][][] = new int[n+1][m+1][m+1];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                Arrays.fill(dp[i][j],-1);
            }
        }
        return f(0,0,m-1,dp,grid);
    }
    

    public static int f(int i,int j1,int j2,int[][][] dp,int[][] a){
        int n = a.length,m = a[0].length;
        if(j1<0||j1>=m||j2<0||j2>=m)return (int)-1e8;
        if(i==n-1){
            if(j1==j2){
                return a[i][j1];
            }else{
                return a[i][j1]+a[i][j2];
            }
        }
        
        if(dp[i][j1][j2]!=-1)return dp[i][j1][j2];
        int maxi =Integer.MIN_VALUE;
        for(int dj1 = -1;dj1<=1;dj1++){
            for(int dj2 = -1;dj2<=1;dj2++){
                int nj1 = j1+dj1,nj2 = j2+dj2;
                int value =0;
                if((nj1>=0)&&(nj1<m)&&(nj2>=0)&&(nj2<m)){
                    if(j1==j2){
                        value = a[i][j1];
                    }else{
                        value = a[i][j1]+a[i][j2];
                    }
                    value += f(i+1,nj1,nj2,dp,a);
                    maxi = Math.max(maxi,value);
                }
            }
        }
        return dp[i][j1][j2] = maxi;
    }
}