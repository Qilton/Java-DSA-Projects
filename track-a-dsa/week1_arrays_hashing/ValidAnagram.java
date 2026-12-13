package week1_arrays_hashing;

import common.Assert;

import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.Hashtable;

/**
 * Day 1 - NeetCode 150: Valid Anagram (LeetCode 242)
 * Return true if t is an anagram of s, and false otherwise.
 */
public class ValidAnagram {
    public boolean isAnagram(String s, String t) {
        // TODO: Implement from scratch (no AI!)
        if(s.length()!=t.length()){
            return false;
        }
//        Comparing two hashTable
//        HashMap<Character,Integer> index1= new HashMap<>();
//        HashMap<Character,Integer> index2= new HashMap<>();
//
//        for(int i=0;i<s.length();i++){
//            index1.put(s.charA3t(i),index1.getOrDefault(s.charAt(i),0)+1);
//            index2.put(t.charAt(i),index2.getOrDefault(t.charAt(i),0)+1);
//        }
//
//        if(index1.equals(index2)){
//            return true;
//        }

        // Freq
        int freq[]=new int[26];
        int len=s.length();
        for(int i=0;i<len;i++){
            char ch=s.charAt(i);
            int index=ch-'a';
            freq[index]++;
        }

        for(int i=0;i<len;i++){
            char ch=t.charAt(i);
            int index=ch-'a';
            if(freq[index]==0){
                return false;
            }
            freq[index]--;
        }
        return true;
    }

    public static void main(String[] args) {
        ValidAnagram sol = new ValidAnagram();
        Assert.check(sol.isAnagram("anagram", "nagaram"), true, "example 1");
        Assert.check(sol.isAnagram("rat", "car"), false, "example 2");
        Assert.check(sol.isAnagram("a", "ab"), false, "different lengths");
    }
}
