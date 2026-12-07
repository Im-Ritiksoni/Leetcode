class Solution {
    public int maximumWealth(int[][] accounts) {

        int sum=0;
        for(int i[]:accounts)
        {
       int wealth=0;
       for(int amount:i){
        wealth+=amount;
       }
       sum=Math.max(sum,wealth);
                }
                return sum;
            
          
    }
}