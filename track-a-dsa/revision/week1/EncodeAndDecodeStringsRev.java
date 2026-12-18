package revision.week1;

import common.Assert;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Week 1 Revision: Encode and Decode Strings (LeetCode 271)
 * Target: Clean O(n) encode (using StringBuilder) + clean decode from scratch.
 */
public class EncodeAndDecodeStringsRev {
    public String encode(List<String> strs) {
        // TODO: Re-solve from scratch without peeking!
        StringBuilder s=new StringBuilder();
        for(String str:strs){
            s.append(str.length()).append("%").append(str);
        }

        return s.toString();
    }

    public List<String> decode(String str) {
        // TODO: Re-solve from scratch without peeking!
        List<String> result=new ArrayList<String>();
        int i=0;
        while(i<str.length()){
            int j=i;
            while(str.charAt(j)!='%'){
                j++;
            }
            int length=Integer.parseInt(str.substring(i,j));
            result.add(str.substring(j+1,j+length+1));
            i=j+length+1;
        }
        return result;
    }

    public static void main(String[] args) {
        EncodeAndDecodeStringsRev sol = new EncodeAndDecodeStringsRev();

        List<String> ex1 = Arrays.asList("neet", "code", "love", "you");
        System.out.println(sol.encode(ex1));;
        Assert.check(sol.decode(sol.encode(ex1)), ex1, "example 1");

        List<String> ex2 = Arrays.asList("we", "say", ":", "yes", "!@#$%^&*()");
        Assert.check(sol.decode(sol.encode(ex2)), ex2, "special chars");

        List<String> tricky = Arrays.asList("4#fake", "", "12#hello", "#");
        Assert.check(sol.decode(sol.encode(tricky)), tricky, "delimiters & empty string");

        List<String> empty = new ArrayList<>();
        Assert.check(sol.decode(sol.encode(empty)), empty, "empty list");
    }
}
