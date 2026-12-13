package week1_arrays_hashing;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class GroupAnagrams {
    public List<List<String>> groupAnagrams(String[] strs) {
         HashMap<String, List<String>> mpp=new HashMap<>();
        int n = strs.length;

        for(int i=0;i<n;i++){
            char[] chars = strs[i].toCharArray();
            Arrays.sort(chars);
            String sorted = new String(chars);

            if(mpp.containsKey(sorted)){
                mpp.get(sorted).add(strs[i]);
            }else{
                List<String> add = new ArrayList<>();
                add.add(strs[i]);
                mpp.put(sorted, add);
            }
        }
        List<List<String>> result=new ArrayList<>();
        mpp.forEach((key,value)->{
            result.add(value);
        });
        return result;
    }
}
