class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] a = new int[26];
        Arrays.fill(a,-1);
        long sum =0;
        for(int i = 0;i<n;i++){
            int x = s.charAt(i)-'a';
            int prev = a[x];
            long contri = (long)(i-prev)*(n-i);
            sum += contri;
            a[x] = i;
        }
        return sum;
    }
}