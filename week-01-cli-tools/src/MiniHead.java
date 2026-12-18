import java.io.*;

/**
 * Day 6: Mini head -n
 * - Print the first N lines of a file (or System.in) using BufferedReader, defaulting to N = 10.
 * - Stop reading immediately once N lines are printed.
 */
public class MiniHead {
    public static void head(InputStream input,int noOfLines){
        try(BufferedReader reader=new BufferedReader(new InputStreamReader(input))){
            String line;
            int lineNo=0;
            while((lineNo<noOfLines&&(line=reader.readLine())!=null)){
                lineNo+=1;
                System.out.println(line);
            }
        }catch (FileNotFoundException e){
            System.err.println("File not found"+e.getMessage());
            System.exit(1);
        }catch (IOException e){
            System.err.println("I/O error"+e.getMessage());
            System.exit(1);
        }
    }

    public static void main(String[] args) {
        String error="Invalid Arguments";
        String filepath=null;
        int noOfLines=10;
        for(int i=0;i<args.length;i++){
            if(args[i].equals("-n")){
                if (i + 1 >= args.length) {
                    System.err.println(error);
                    System.exit(1);
                }
                try {
                    noOfLines = Integer.parseInt(args[i + 1]);
                } catch (NumberFormatException e) {
                    System.err.println(error+e.getMessage());
                    System.exit(1);
                }
                if (noOfLines < 0) {
                    System.err.println(error);
                    System.exit(1);
                }
                i++;
            }else if(args[i].startsWith("-")){
                System.err.println("Invalid Command");
                System.exit(1);
            }else{
                filepath=args[i];
            }
        }
        if(filepath==null){
            head(System.in,noOfLines);
        }else{
            try(FileInputStream fi=new FileInputStream(filepath)){
                head(fi,noOfLines);
            }catch (FileNotFoundException e){
                System.err.println("File not found"+e.getMessage());
                System.exit(1);
            }catch (IOException e){
                System.err.println("I/O error"+e.getMessage());
                System.exit(1);
            }

        }
    }
}
