package week2_two_pointers_sliding_window;

import common.Assert;

import java.util.HashMap;

/**
 * Day 11 - NeetCode 150: Longest Substring Without Repeating Characters (LeetCode 3)
 * Given a string s, find the length of the longest substring without duplicate characters.
 * Target: O(n) time using sliding window.
 */
public class LongestSubstringWithoutRepeatingCharacters {
    public int lengthOfLongestSubstring(String s) {
        // TODO: Implement from scratch (no AI!)
        HashMap<Character, Integer> mpp = new HashMap<Character, Integer>();

        if(s.isEmpty()){
            return 0;
        }

        int max = 0;
        int left = 0;
        int right = 1;
        mpp.put(s.charAt(0), 0);

        while (right < s.length()) {
            if (mpp.containsKey(s.charAt(right))) {
                left = Math.max(left, mpp.get(s.charAt(right)) + 1);
            }
            mpp.put(s.charAt(right),right);
            int length = right - left + 1;
            if (length > max) {
                max = length;
            }

            right++;
        }
        return max;
    }

    public static void main(String[] args) {
        LongestSubstringWithoutRepeatingCharacters sol = new LongestSubstringWithoutRepeatingCharacters();
        Assert.check(sol.lengthOfLongestSubstring("abcabcbb"), 3, "example 1");
        Assert.check(sol.lengthOfLongestSubstring("bbbbb"), 1, "example 2");
        Assert.check(sol.lengthOfLongestSubstring("pwwkew"), 3, "example 3");
        Assert.check(sol.lengthOfLongestSubstring(""), 0, "empty string");
        Assert.check(sol.lengthOfLongestSubstring("dvdf"), 3, "overlapping duplicate");
    }
}
