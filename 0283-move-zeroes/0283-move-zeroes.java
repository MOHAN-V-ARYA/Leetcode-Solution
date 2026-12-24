class Solution {
    public void moveZeroes(int[] nums) {
        // int j=0;
        // for(int i=0;i<nums.length;i++){
        //     if(nums[i] != 0){
        //     nums[j++]=nums[i];
        //     }
        // }
        // for(;j<nums.length;j++){
        //     nums[j]=0;
        // }
    int i,j=0;

    for(i=0;i<nums.length;i++){
            if(nums[i] != 0 ){
                if(i !=j ){
                    int temp=nums[i];
                    nums[i]=nums[j];
                    nums[j]=temp;
            }
            j++;
        }
    }
    
    
    }
}