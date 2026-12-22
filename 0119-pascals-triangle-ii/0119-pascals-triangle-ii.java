class Solution {
    public List<Integer> getRow(int rowIndex) {
        int count=0;
        if(rowIndex == 0){
            List<Integer> result= new ArrayList<>();
            result.add(1);
            return result;
        }
        List<List<Integer>> row=new ArrayList<>();

        for(int i=0;i<=rowIndex;i++){
            List<Integer> result = new ArrayList<>();
            for(int j=0;j<=i;j++){
                if(j==0 || j==i){
                    result.add(1);
                }else{
                    int val=row.get(i-1).get(j-1)+row.get(i-1).get(j);    
                    result.add(val);
                }
            }
            row.add(result);
            
        }
           
     return row.get(rowIndex); 
    }
}