/*Best Time to Buy and Sell a Stock Optimal
O(N)
O(1)*/

class Solution {
    public int maxProfit(int[] prices) {
        int i=0,j=1;
        int n=prices.length;
        int max=0;
        while(j<n){
            if(!(prices[i]<prices[j])){
                i=j;
                j++;
            }else{
                max=Math.max(max,prices[j]-prices[i]);
                j++;
            }
        }
        return max;
    }
}
