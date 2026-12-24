class Solution {
    public int maxProfit(int[] prices) {
        int max=0;
int i,j=0;
        for(i=0,j=i;i<prices.length;i++){
            if(i > j && prices[j] < prices[i]){
                
                int cur_max=prices[i]-prices[j];
                if(cur_max>max)max=cur_max;
               
            }else{ j =i ;}
        }
        return max;
    }
}