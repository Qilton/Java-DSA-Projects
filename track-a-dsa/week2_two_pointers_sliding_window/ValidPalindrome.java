package week2_two_pointers_sliding_window;

import common.Assert;

import java.util.Locale;

/**
 * Day 8 - NeetCode 150: Valid Palindrome (LeetCode 125)
 * Return true if s is a palindrome after converting uppercase to lowercase and
 * removing all non-alphanumeric characters, false otherwise.
 * Target: O(n) time, O(1) extra space using two pointers.
 */
public class ValidPalindrome {
    public boolean isPalindrome(String s) {
        // TODO: Implement from scratch (no AI!)
        StringBuilder check=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(Character.isLetterOrDigit(c)){
                check.append(Character.toLowerCase(c));
            }
        }
        int n=check.length();
        int i=0;
        int j=n-1;
        while(i<j){
            if(check.charAt(i)!=check.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    public static void main(String[] args) {
        ValidPalindrome sol = new ValidPalindrome();
        Assert.check(sol.isPalindrome("A man, a plan, a canal: Panama"), true, "example 1");
        Assert.check(sol.isPalindrome("race a car"), false, "example 2");
        Assert.check(sol.isPalindrome(" "), true, "blank / punctuation only");
        Assert.check(sol.isPalindrome("0P"), false, "digits + letters");
    }
}
