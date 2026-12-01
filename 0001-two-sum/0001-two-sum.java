class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        HashMap<Integer,Integer> hp =new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int x = nums[i];
            int y = target-x;
            if(hp.containsKey(target-x)){
                return new int[]{hp.get(y),i};
            }
            hp.put(nums[i],i);
            // hp.put(x,hp.getOrDefault(x,0)+1);
        }
        // for(int x:nums){
        //     {
                
        //     }
        // }
        return new int[]{};
    }
}