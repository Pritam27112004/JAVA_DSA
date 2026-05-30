public class buySellStocks {
    public static int buyAndSellStocks(int prices[]){
            int buyPrice = Integer.MAX_VALUE;
            int maxProfit = 0;
            for(int i = 0;i<prices.length;i++){
                //profit day
                if(buyPrice<prices[i]){
                    int profit = prices[i] - buyPrice ; //todays profit
                    maxProfit = Math.max(maxProfit,profit); //profit throughout all days
                }
                else{  //buyPrice>prices[i]
                buyPrice = prices[i]; //update buyPrice to the lowest price

                }
            }
            return maxProfit;
    }
    public static void main(String[] args) {
        
        int prices[] = {7,1,5,3,6,4};
        System.out.print(buyAndSellStocks(prices));

        
    }
}