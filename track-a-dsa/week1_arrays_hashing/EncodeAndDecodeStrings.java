package week1_arrays_hashing;

import common.Assert;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Day 6 - NeetCode 150: Encode and Decode Strings (LeetCode 271 / free on neetcode.io & LintCode 659)
 * Design an algorithm to encode a list of strings to a single string, then decode it back
 * to the exact original list. Strings may contain ANY characters (including '#', digits, spaces, "").
 */
public class EncodeAndDecodeStrings {
    public String encode(List<String> strs) {
        // TODO: Implement from scratch (no AI!)
        int n=strs.size();
        String encoded="";
        for(int i=0;i<n;i++){
            String s=strs.get(i);
            int l=s.length();

            encoded+=l+"%"+s;
        }
        return encoded;
    }

    public List<String> decode(String str) {
        // TODO: Implement from scratch (no AI!)
        List<String> strs=new ArrayList<>();
        int i = 0;
        while (i < str.length()) {
            int j = i;
            while (str.charAt(j) != '%') j++;
            int l = Integer.parseInt(str.substring(i, j));
            strs.add(str.substring(j + 1, j + 1 + l));
            i = j + 1 + l;
        }

        return strs;
    }

    public static void main(String[] args) {
        EncodeAndDecodeStrings sol = new EncodeAndDecodeStrings();

        List<String> ex1 = Arrays.asList("neet", "code", "love", "you");

        Assert.check(sol.decode(sol.encode(ex1)), ex1, "example 1");

        List<String> ex2 = Arrays.asList("we", "say", ":", "yes", "!@#$%^&*()");
        System.out.println(sol.encode(ex2));
        Assert.check(sol.decode(sol.encode(ex2)), ex2, "special chars");

        List<String> tricky = Arrays.asList("4#fake", "", "12#hello", "#");
        Assert.check(sol.decode(sol.encode(tricky)), tricky, "delimiters & empty string");

        List<String> empty = new ArrayList<>();
        Assert.check(sol.decode(sol.encode(empty)), empty, "empty list");
    }
}
