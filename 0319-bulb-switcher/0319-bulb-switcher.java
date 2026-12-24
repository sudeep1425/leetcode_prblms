class Solution {
    public int bulbSwitch(int n) {
        // boolean[] a = new boolean[n+1];
        // for(int i = 1;i<=n;i++){
        //     for(int j = i;j<=n;j += i){
        //         a[j]=!a[j];
        //         // a[i*j] = (a[i*j])?1:0;
        //     }
        // }
        // int count = 0;
        // for(int i =1;i<=n;i++){
        //     if(a[i]){
        //         count++;
        //     }
        // }
        // return count;
        return (int)Math.sqrt(n);
    }
}