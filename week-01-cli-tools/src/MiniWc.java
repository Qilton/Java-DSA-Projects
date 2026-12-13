import java.io.*;

/**
 * Day 2: Mini wc (Part 1) - Read a file with BufferedReader; count bytes, lines, words. Verify against `wc`.
 * Day 3: Mini wc (Part 2) - Add flag parsing (-l, -w, -c) and read from System.in when no filename is passed.
 */
public class MiniWc {
    public static void main(String[] args) {
        // TODO: Implement Day 2-3 Mini wc
        if(args.length==0){
            System.err.println("No file mentioned");
            System.exit(1);
        }

        try (FileInputStream reader = new FileInputStream(args[0])){
            byte[] buff=new byte[1024];
            int bytesRead;
            long bytes=0;
            long lines=0;
            long words=0;
            boolean isWord=false;
            while ((bytesRead = reader.read(buff)) != -1) {

                for(int i=0;i<bytesRead;i++){
                    if(buff[i]==0xA){
                        lines++;
                    }
                    int c = buff[i] & 0xFF;
                    if(Character.isWhitespace(c)){
                        isWord=false;
                    }else{
                        if(isWord==false){
                            isWord=true;
                            words++;
                        }
                    }

                }
                bytes+=bytesRead;
            }
            System.out.println("No. of lines: "+ lines);
            System.out.println("No. of words: "+ words);
            System.out.println("No. of bytes: "+ bytes);
        }catch (FileNotFoundException e){
            System.err.println("File not found: "+e.getMessage());
            System.exit(1);
        }catch (IOException e){
            System.err.println("I/O error: "+ e.getMessage() );
            System.exit(1);
        }
    }
}
