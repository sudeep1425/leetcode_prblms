class Solution {
    public int fib(int n) {
        int prev = 1,prev2 = 0,cur=0;
        for(int i=2;i<=n;i++){
            cur = prev+prev2;
            prev2 = prev;
            prev = cur;
        }
        if(n==1)return 1;
        return cur;
    }
}