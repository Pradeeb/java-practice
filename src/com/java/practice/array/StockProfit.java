package com.java.practice.array;

//Given an array representing stock prices for 7 days, find the best day to buy and sell to get the maximum profit.
public class StockProfit {

    public static void main(String[] args) {

        int[] prices = {100,10, 25, 42, 21, 13,5,86};

        int minPrice = prices[0];
        int maxProfit = 0;

        int buyDay = 0;
        int sellDay = 0;

        for (int i = 1; i < prices.length; i++) {

            // Find minimum buying price
            if (prices[i] < minPrice) {
                minPrice = prices[i];
                buyDay = i;
            }

            // Calculate profit
            int profit = prices[i] - minPrice;

            // Find maximum profit
            if (profit > maxProfit) {
                maxProfit = profit;
                sellDay = i;
            }
        }

        System.out.println("Buy Price: " + prices[buyDay]);
        System.out.println("Buy Day: " + (buyDay + 1));

        System.out.println("Sell Price: " + prices[sellDay]);
        System.out.println("Sell Day: " + (sellDay + 1));

        System.out.println("Maximum Profit: " + maxProfit);
    }
}