import java.io.*;
import java.util.ArrayDeque;

/**
 * Day 6: Mini tail -n
 * - Print the last N lines of a large file using a fixed-size ArrayDeque (ring buffer)
 *   so you never load the whole file into RAM.
 */
public class MiniTail {
    public static void tail(InputStream input, int noOfLines){
        ArrayDeque<String> deque=new ArrayDeque<String>();
        if(noOfLines==0){
            return;
        }
        try(BufferedReader reader=new BufferedReader(new InputStreamReader(input))){
            String line;
            while(((line=reader.readLine())!=null)){
                deque.offerLast(line);
                if(deque.size()>noOfLines){
                    deque.pollFirst();
                }
            }
            for (String l : deque) {
                System.out.println(l);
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
            tail(System.in,noOfLines);
        }else{
            try(FileInputStream fi=new FileInputStream(filepath)){
                tail(fi,noOfLines);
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
