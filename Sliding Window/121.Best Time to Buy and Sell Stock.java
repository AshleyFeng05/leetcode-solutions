/*
 * @lc app=leetcode id=121 lang=java
 * @lcpr version=30404
 *
 * [121] Best Time to Buy and Sell Stock
 */

// @lc code=start
class Solution {
    public int maxProfit(int[] prices) {
        int minPrice = prices[0];
        int maxProfit = 0;
        for (int i = 0; i < prices.length; i++) {
            int currentPrice = prices[i];
            if (maxProfit < currentPrice - minPrice) {
                maxProfit = currentPrice - minPrice;
            }
            if (minPrice > currentPrice) {
                minPrice = currentPrice;
            }
        }
        return maxProfit;
    }
}
// @lc code=end

/*
 * // @lcpr case=start
 * // [7,1,5,3,6,4]\n
 * // @lcpr case=end
 * 
 * // @lcpr case=start
 * // [7,6,4,3,1]\n
 * // @lcpr case=end
 * 
 */
