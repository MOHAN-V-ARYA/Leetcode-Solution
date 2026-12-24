class Solution {
    public int maxSubArray(int[] nums) {
        int max=nums[0];
        int i;
int cur_max=max;
        for(i=1;i<nums.length;i++){
            // cur_max=Math.max(nums[i],cur_max+nums[i]); 
             if(cur_max+nums[i] > nums[i]){
                cur_max+=nums[i];
             }else{
                cur_max=nums[i];
             }

            if(max < cur_max)max=cur_max;
        }
        return max;
    }
}