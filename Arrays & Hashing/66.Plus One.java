/*
 * @lc app=leetcode id=66 lang=java
 * @lcpr version=30404
 *
 * [66] Plus One
 */

// @lc code=start
class Solution {
    public int[] plusOne(int[] digits) {
       for(int i = digits.length - 1;i >= 0 ;i--) {
        if (digits[i] < 9) {
            digits[i]++;
            return digits;
        }
        digits[i] = 0;
       }
       digits = new int[digits.length + 1];
       digits[0] = 1;
       return digits;
    }
}
// @lc code=end



/*
// @lcpr case=start
// [1,2,3]\n
// @lcpr case=end

// @lcpr case=start
// [4,3,2,1]\n
// @lcpr case=end

// @lcpr case=start
// [9]\n
// @lcpr case=end

 */

