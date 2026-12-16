class Solution {
    public int rob(int[] nums) {
        if(nums.length == 1)return nums[0];
        if(nums.length == 0)return 0;
        int[] dp = new int[nums.length+1];
        int prev = nums[0];
        int prev2 =0;
        int curr=0;
        for(int i=1;i<nums.length;i++){
            int take = nums[i];
            if(i>1){
                take += prev2;
            }
            int untake = prev;
            curr = Math.max(take,untake);
            prev2 = prev;
            prev = curr;
        }
        return curr;
    }
}