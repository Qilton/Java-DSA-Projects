import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Day 4: Mini grep (Part 1) - Search string + filename, read line-by-line with BufferedReader, print matches with line numbers.
 * Day 5: Mini grep (Part 2) - Add -i (case-insensitive) and -v (invert match) flags, plus multiple files.
 */
public class MiniGrep {


    public static void main(String[] args) {
        // TODO: Implement Day 4-5 Mini grep
        if(args.length<2){
            System.err.println("Not enough arguments");
            System.exit(1);
        }

        List<String> files = new ArrayList<>();
        String search=null;
        boolean caseInsensitive=false;
        boolean invert=false;

        for(int i=0;i< args.length;i++){
            if(args[i].equals("-i")){
                caseInsensitive=true;
            }else if(args[i].equals("-v")){
                invert=true;
            }
            else if(args[i].startsWith("-")){
                System.err.println("Not a valid flag");
                System.exit(1);
            }else if(search==null){
                search=args[i];
            }else{
                files.add(args[i]);
            }
        }
        if (search == null || files.isEmpty()){
            System.err.println("No file or search mentioned");
            System.exit(1);
        }
        boolean found=false;

        if(caseInsensitive==true){
           search= search.toLowerCase();
        }

        for(int i=0;i<files.size();i++){
            int lineNo=0;
            try(BufferedReader fi=new BufferedReader(new FileReader(files.get(i)))){
                String line;

                while((line=fi.readLine())!=null){
                    lineNo=lineNo+1;
                    String target = caseInsensitive ? line.toLowerCase() : line;
                    if (target.contains(search)) {
                        if (!invert) {
                            found = true;
                            System.out.println(lineNo + ": " + line);
                        }
                    } else if (invert) {
                        found = true;
                        System.out.println(lineNo + ": " + line);
                    }

                }


            } catch (FileNotFoundException e) {
                System.err.println("File not found");
                System.exit(1);
            }catch(IOException e){
                System.err.println("I/O error");
                System.exit(1);
            }
        }
        if(!found ) System.exit(1);
    }
}
