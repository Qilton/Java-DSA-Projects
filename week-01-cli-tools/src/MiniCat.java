import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/**
 * Day 1: Mini cat
 * - Read a file via FileInputStream in 1024-byte chunks and write to System.out.
 * - Handle missing file exceptions cleanly (non-zero exit code + stderr message).
 */
public class MiniCat {
    public static void main(String[] args) {
        // TODO: Implement Day 1 Mini cat
        if (args.length == 0) {
            System.err.println("No file mentioned to print");
            System.exit(1);
        }
        int lines = 0;
        for (int i = 0; i < args.length; i++) {
            try (FileInputStream fi = new FileInputStream(args[i])) {
                byte[] buff = new byte[5];
                int bytesRead;

                boolean atLineStart = true;
                while ((bytesRead = fi.read(buff)) != -1) {
                    int newlinebyte = 0;
                    int j = 0;
                    for (j = 0; j < bytesRead; j++) {
                        if (buff[j] == 0xA) {
                            if (atLineStart) {
                                System.out.print(++lines + " ");
                            }

                            System.out.write(buff, newlinebyte, j - newlinebyte + 1);
                            atLineStart = true;
                            newlinebyte = j + 1;
                        }
                    }
                    if (newlinebyte < bytesRead) {
                        if(atLineStart) {

                            System.out.print(++lines + " ");
                        }
                            System.out.write(buff, newlinebyte, j - newlinebyte);
                            atLineStart=false;


                    }
                }
                System.out.flush();
            } catch (FileNotFoundException e) {

                System.err.println("The file does not exist: " + e.getMessage());
                System.exit(1);
            } catch (IOException e) {
                System.err.println("Error while reading or closing the file: " + e.getMessage());
                System.exit(1);
            }
        }

    }
}

