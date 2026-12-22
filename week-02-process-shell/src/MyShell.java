import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Stream;

/**
 * Day 11: Interactive REPL Loop (`mysh>`) - Parse commands/args; support `exit` and `cd`.
 * Day 12: I/O Redirection - Support `mysh> ls > out.txt` using ProcessBuilder.Redirect.
 * Day 13: Basic Piping (`|`) - Connect stdout of process 1 to stdin of process 2.
 */
public class MyShell {

    private static void executeCommand(String[] tokens, Path currentDir) {
        ProcessBuilder pb = new ProcessBuilder(tokens);
        pb.directory(currentDir.toFile());

        try {
            Process process = pb.start();

            Thread stdoutThread = new Thread(() -> {
                try {
                    process.getInputStream().transferTo(System.out);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            });
            stdoutThread.start();

            Thread stderrThread = new Thread(() -> {
                try {
                    process.getErrorStream().transferTo(System.err);
                } catch (IOException e) {
                    e.printStackTrace();
                }

            });
            stderrThread.start();
            process.waitFor();
            stdoutThread.join();
            stderrThread.join();

        } catch (IOException e) {
            System.err.println("Command execution failed: " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    public static void main(String[] args) {
        // TODO: Implement Day 11-13 Mini Shell1

        System.out.print("mysh> ");
        Path currentDir = Paths.get(System.getProperty("user.dir"));
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
            String line;
            while ((line = reader.readLine()) != null) {

                String[] tokens = line.trim().split("\\s+");

                if (line.trim().isEmpty()) {
                    System.out.print("mysh> ");
                    continue;
                }
                else if (tokens[0].equals("exit")) {
                    break;
                }
                else if (tokens[0].equals("cd")) {

                    if (tokens.length < 2) {
                        currentDir = Paths.get(System.getProperty("user.home"));
                    } else {
                        Path movingdir = currentDir.resolve(tokens[1]).normalize();

                        if (Files.isDirectory(movingdir)) {
                            currentDir = movingdir;
                        } else {
                            System.err.println("Directory does not exist");
                        }
                    }


                }
                else{
                    executeCommand(tokens,currentDir);
                }



                System.out.print("mysh> ");
            }
        } catch (IOException e) {
            System.err.println("I/O error: " + e.getMessage());
            System.exit(1);
        }
    }

}
