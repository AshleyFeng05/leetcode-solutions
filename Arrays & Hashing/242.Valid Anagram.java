/*
 * @lc app=leetcode id=242 lang=java
 * @lcpr version=30404
 *
 * [242] Valid Anagram
 */

// @lc code=start

import java.util.HashMap;
import java.util.Map;

class Solution {
    public boolean isAnagram_withHashMap(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        Map<Character, Integer> count = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            count.put(s.charAt(i), count.getOrDefault(s.charAt(i), 0) + 1);
            count.put(t.charAt(i), count.getOrDefault(t.charAt(i), 0) - 1);
        }
        for (char c : count.keySet()) {
            if (count.get(c) != 0) {
                return false;
            }
        }
        return true;
    }

    public boolean isAnagram_withArray(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        int[] count = new int[26];
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }
        for (int c : count) {
            if (c != 0) {
                return false;
            }
        }
        return true;
    }
}
// @lc code=end

/*
 * // @lcpr case=start
 * // "anagram"\n"nagaram"\n
 * // @lcpr case=end
 * 
 * // @lcpr case=start
 * // "rat"\n"car"\n
 * // @lcpr case=end
 * 
 */
