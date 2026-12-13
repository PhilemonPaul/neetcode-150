import java.util.*;
/*
You are given an integer array prices where prices[i] is the price of NeetCoin on the ith day.
You may choose a single day to buy one NeetCoin and choose a different day in the future to sell it.
Return the maximum profit you can achieve. You may choose to not make any transactions, in which case the profit would be 0.

Example 1:
Input: prices = [10,1,5,6,7,1]
Output: 6
Explanation: Buy prices[1] and sell prices[4], profit = 7 - 1 = 6.

Example 2:
Input: prices = [10,8,7,5,2]
Output: 0

Explanation: No profitable transactions can be made, thus the max profit is 0.

*/
public class bestTimeToBuyAndSell {
    public static int helper(int[] prices){
        int low = 0;
        int n = prices.length;
        int high = 1;
        //if(n == 1) return 0;
        int profit = 0;
        while(high < n){
            int price = prices[high] - prices[low];
            profit = Math.max(profit , price);
            if( price < 0){
                low = high;
                high = low + 1;
            }
            else{
                high++;
            }
        }
        return profit > 0 ? profit : 0;
    }
    public static void main(String[] args) {
        int[] prices={10,1,5,6,7,1};
        System.out.println(helper(prices));
    }
}
