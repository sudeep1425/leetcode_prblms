class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length;
        // int m = edges[0].length;
        int[] cnt = new int[n+2];
        for(int i = 0;i<n;i++){
            for(int j = 0;j<2;j++){
                cnt[edges[i][j]]++;
            }
        }
        int max = 0;
        int ans  =0;
        for(int i=1;i<=n+1;i++){
            if(cnt[i]>max){
                max = cnt[i];
                ans = i;
            }
        }
        return ans;
    }
}