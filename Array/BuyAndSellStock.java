public class BuyAndSellStock {
    public static int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;

        int maxProfit = 0;

        for (int price : prices) {
            if (price < minPrice) {
                minPrice = price;
            }
            else {
                maxProfit = Math.max(maxProfit, price - minPrice);
            }
        }

        return maxProfit;
    }


    public static void main(String[] args) {
        
        int[] stockPrice = {120, 122, 118, 128, 122, 115, 121};
        int maximumProfit = maxProfit(stockPrice);
        System.out.println("Maximum Profit : "+ maximumProfit);
    }
}