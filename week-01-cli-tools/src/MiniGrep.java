import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Day 4: Mini grep (Part 1) - Search string + filename, read line-by-line with BufferedReader, print matches with line numbers.
 * Day 5: Mini grep (Part 2) - Add -i (case-insensitive) and -v (invert match) flags, plus multiple files.
 */
public class MiniGrep {


    public static void main(String[] args) {
        if(args.length<2){
            System.err.println("Not enough arguments");
            System.exit(1);
        }

        List<String> files = new ArrayList<>();
        String search=null;
        boolean caseInsensitive=false;
        boolean invert=false;

        for(String arg:args){
            if(arg.equals("-i")){
                caseInsensitive=true;
            }else if(arg.equals("-v")){
                invert=true;
            }
            else if(arg.startsWith("-")){
                System.err.println("Not a valid flag");
                System.exit(1);
            }else if(search==null){
                search=arg;
            }else{
                files.add(arg);
            }
        }
        if (search == null || files.isEmpty()){
            System.err.println("No file or search mentioned");
            System.exit(1);
        }
        boolean found=false;

        if(caseInsensitive){
           search= search.toLowerCase();
        }

        for(String file:files){
            int lineNo=0;
            try(BufferedReader fi=new BufferedReader(new FileReader(file))){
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
                System.err.println("File not found"+e.getMessage());
                System.exit(1);
            }catch(IOException e){
                System.err.println("I/O error"+e.getMessage());
                System.exit(1);
            }
        }
        if(!found ) System.exit(1);
    }
}
