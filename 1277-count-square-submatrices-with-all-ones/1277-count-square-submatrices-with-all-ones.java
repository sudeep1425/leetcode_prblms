class Solution {
    public int countSquares(int[][] matrix) {
        int n = matrix.length;
        int sum =0;
        int m = matrix[0].length;
        int[] dp = new int[m];
        // for(int i=0;i<n;i++){
        //     dp[i][0] = matrix[i][0];
        //     sum += dp[i][0];
        // }
        for(int i = 0;i<m;i++){
            dp[i] = matrix[0][i];
            sum += dp[i];
        }
        
        for(int i = 1;i<n;i++){
            int temp[] = new int[m];
            temp[0] = matrix[i][0];
            sum += temp[0];
            for(int j = 1;j<m;j++){
                if(matrix[i][j]==1){
                    temp[j] = 1+Math.min(dp[j],Math.min(dp[j-1],temp[j-1]));
                }else{
                    temp[j] = 0;
                }
                sum += temp[j];
            }
            dp = temp;
        }
        // for(int i = 0;i<n;i++){

        // }
        return sum;
    }
}