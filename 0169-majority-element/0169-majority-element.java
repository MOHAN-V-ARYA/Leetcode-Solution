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

/*
sbove my code is O(n) but to optimize space complexity use below code 
current space complexity O(n) 
Boyer-Moore Voting Algorithm ($O(n)$ Time, $O(1)$ Space)
int candidate = 0;
        int count = 0;

        for (int num : nums) {
            if (count == 0) {
                candidate = num;
            }
            
            if (num == candidate) {
                count++;
            } else {
                count--;
            }
        }

        return candidate;*/
    }
}