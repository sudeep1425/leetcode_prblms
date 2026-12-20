class Solution {
    public long subArrayRanges(int[] nums) {
        int n=nums.length;
        long min = 0,max=0,sum=0;
        for(int i=0;i<n;i++){
            max = nums[i];
            min =nums[i];
            for(int j = i;j<n;j++){
                min = Math.min(min,nums[j]);
                max = Math.max(max,nums[j]);
                sum += Math.abs(max-min);
            }
        }
        return sum;
    }
}