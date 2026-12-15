import java.io.*;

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
        boolean found=false;
        int lineNo=0;
        try(BufferedReader fi=new BufferedReader(new FileReader(args[1]))){
                String line;

                while((line=fi.readLine())!=null){
                    lineNo=lineNo+1;
                    if(line.contains(args[0])){
                            found=true;
                            System.out.println(lineNo+": "+line);
                    }

                }
                if(!found) System.exit(1);

        } catch (FileNotFoundException e) {
            System.err.println("File not found");
            System.exit(1);
        }catch(IOException e){
            System.err.println("I/O error");
            System.exit(1);
        }
    }
}
