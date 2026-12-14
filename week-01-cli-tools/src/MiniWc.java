import java.io.*;

/**
 * Day 2: Mini wc (Part 1) - Read a file with BufferedReader; count bytes, lines, words. Verify against `wc`.
 * Day 3: Mini wc (Part 2) - Add flag parsing (-l, -w, -c) and read from System.in when no filename is passed.
 */
public class MiniWc {
    private static void helper(InputStream reader, boolean showLines, boolean showWords, boolean showBytes, boolean showAll) {
        byte[] buff = new byte[1024];
        int bytesRead;

        long bytes = 0;
        long lines = 0;
        long words = 0;
        boolean isWord = false;

    try {
        while ((bytesRead = reader.read(buff)) != -1) {

            for (int i = 0; i < bytesRead; i++) {
                if (buff[i] == 0xA) {
                    lines++;
                }
                int c = buff[i] & 0xFF;
                if (Character.isWhitespace(c)) {
                    isWord = false;
                } else {
                    if (!isWord) {
                        isWord = true;
                        words++;
                    }
                }

            }
            bytes += bytesRead;
        }
    }  catch (IOException e){
        System.err.println("Error: "+ e.getMessage() );
        System.exit(1);
    }

        if (showLines || showAll) System.out.println("No. of lines: " + lines);
        if (showWords || showAll) System.out.println("No. of words: " + words);
        if (showBytes || showAll) System.out.println("No. of bytes: " + bytes);
    }

    public static void main(String[] args) {
        // TODO: Implement Day 2-3 Mini wc
        boolean showBytes = false;
        boolean showLines = false;
        boolean showWords = false;
        String filePath = null;
        for (int i = 0; i < args.length; i++) {
            if (args[i].equals("-l")) {
                showLines = true;
            } else if (args[i].equals("-w")) {
                showWords = true;
            } else if (args[i].equals("-c")) {
                showBytes = true;
            } else if (args[i].startsWith("-")) {
                System.err.println("No such flag");
                System.exit(1);
            } else {
                filePath = args[i];
            }
        }
        boolean showAll = !showLines && !showWords && !showBytes;
        if (filePath == null) {
            helper(System.in, showLines, showWords, showBytes, showAll);
        } else {

            try (FileInputStream reader = new FileInputStream(filePath)) {
                helper(reader, showLines, showWords, showBytes, showAll);
            } catch (FileNotFoundException e) {
                System.err.println("File not found: " + e.getMessage());
                System.exit(1);
            } catch (IOException e) {
                System.err.println("I/O error: " + e.getMessage());
                System.exit(1);
            }
        }
    }
}
