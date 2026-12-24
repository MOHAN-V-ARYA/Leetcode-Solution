class Solution {
    public int majorityElement(int[] nums) {
        int max=0,n_2=nums.length/2;
        Map<Integer,Integer> map=new HashMap<>();

        for(int num : nums){
            if(map.containsKey(num)){
                map.put(num,map.get(num)+1);
            }else{
                map.put(num,1);
            }

            if(map.get(num) > n_2)max=num;


        }
        return max;
    }
}