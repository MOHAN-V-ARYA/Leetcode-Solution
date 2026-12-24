class Solution {
    public int[] twoSum(int[] nums, int target) {

        HashMap <Integer,Integer> map=new HashMap<>();
int i=0;
        for(int num : nums){
            int key=target-num;
            if(map.containsKey(key)){
                return new int[] {map.get(key),i};
            }
            map.put(num,i);
            i++;
        }
return new int[] {};
    }
}