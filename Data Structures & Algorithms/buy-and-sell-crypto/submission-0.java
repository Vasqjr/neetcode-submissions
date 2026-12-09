class Solution {
    public int maxProfit(int[] prices) {
        int i = 0;
        int j = 1;
        int max = 0;
        int currentVal;

        while(j < prices.length){
            currentVal = prices[j] - prices[i];
            if(currentVal < 0){
                i = j;
            } else{
                if(currentVal > max){
                    max = currentVal;
                }
            }
            j++;
        }

        return max;
    }
}
