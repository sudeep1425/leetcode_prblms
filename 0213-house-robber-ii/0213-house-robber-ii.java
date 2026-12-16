class Solution {
    public int rob(int[] nums) {
        if(nums.length==0)return 0;
        if(nums.length==1)return nums[0];
        if(nums.length==2)return Math.max(nums[0],nums[1]);
        int prev2=0;
        int prev = nums[0];
        int curr=0,ans1=0,ans2=0;
        for(int i = 1;i<nums.length-1;i++){
            int take = nums[i];
            if(i>1)take+=prev2;
            int untake = prev;
            ans1 = Math.max(take,untake);
            prev2 = prev;
            prev = ans1;
        }
        prev2=0;
        prev=nums[1];
        for(int i = 2;i<nums.length;i++){
            int take = nums[i];
            if(i>1)take+=prev2;
            int untake = prev;
            ans2 = Math.max(take,untake);
            prev2 = prev;
            prev = ans2;
        }
        return Math.max(ans1,ans2);
    }
}