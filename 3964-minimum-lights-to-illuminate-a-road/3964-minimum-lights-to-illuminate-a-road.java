class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int diff[] = new int[lights.length+1];
        for(int i = 0;i<n;i++){
            if(lights[i]!=0){
                int l = Math.max(0,i-lights[i]);
                int r = Math.min(n-1,i+lights[i]);
                diff[l]++;
                diff[r+1]--;
            }
        }
        for(int i = 1;i<n+1;i++){
            diff[i] += diff[i-1];
        }
        int count = 0;
        // if(diff[0]==0){
        //     diff[2]++;
        //     diff[1]++;
        //     count++;
        // }
        int next = 0;

        for(int i = 0;i<n;i++){
            if(diff[i]==0&&i>=next){
                // diff[i-1]++;
                // diff[i+1]++;
                count++;
                next = i+3;
            }
        }
        return count;
    }
}