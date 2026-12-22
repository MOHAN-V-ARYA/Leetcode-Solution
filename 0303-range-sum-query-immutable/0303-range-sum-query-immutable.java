class NumArray {
    int[] result;

    public NumArray(int[] nums) {
        result= new  int[nums.length+1];
        for(int i=0;i<nums.length; i++){
            result[i+1]=result[i]+nums[i];
        }
        for(int i=0;i<result.length;i++)
        System.out.print(result[i]+ " ");
        
    }
    
    public int sumRange(int left, int right) {
        return result[right+1] - result[left];
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */